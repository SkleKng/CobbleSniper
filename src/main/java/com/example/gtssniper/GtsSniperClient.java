package com.example.gtssniper;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.argument;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.literal;

public class GtsSniperClient implements ClientModInitializer {

    private static SniperConfig config;
    private static SniperState currentState = SniperState.IDLE;

    // --- Auto Mode Flag ---
    private static boolean isAutoMode = false;

    // The Queue System
    private static final Queue<SniperDeal> dealQueue = new LinkedList<>();

    // Currently Active Deal
    private SniperDeal currentDeal = null;
    private int actionDelay = 0;

    // Keybinds
    private static KeyBinding buyKey;
    private static KeyBinding rejectKey;

    private static final Pattern GTS_PATTERN = Pattern.compile("GTS » (\\w+) has added a \\[(.+?)\\](?: \\(x\\d+\\))? to the GTS for (.+?)!");

    private record SniperDeal(String seller, String itemName, String priceRaw) {}

    @Override
    public void onInitializeClient() {
        config = SniperConfig.load();
        registerCommands();
        registerKeybinds();
        registerEvents();
    }

    private void registerCommands() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            dispatcher.register(literal("gtssniper")
                    .then(literal("reload").executes(context -> {
                        config = SniperConfig.load();
                        context.getSource().sendFeedback(Text.of("§a[GTS Sniper] Config reloaded!"));
                        return 1;
                    }))
                    .then(literal("auto").executes(context -> {
                        isAutoMode = !isAutoMode;
                        String status = isAutoMode ? "§aENABLED" : "§cDISABLED";
                        context.getSource().sendFeedback(Text.of("§e[GTS Sniper] Auto Mode: " + status));
                        return 1;
                    }))
                    .then(literal("list").executes(context -> {
                        context.getSource().sendFeedback(Text.of("§e[GTS Sniper] Targets:"));
                        config.targets.forEach((name, criteria) -> {
                            context.getSource().sendFeedback(Text.of(" - §f" + name + " §7(C:" + criteria.maxCoins + ", G:" + criteria.maxGems + ")"));
                        });
                        return 1;
                    }))
                    .then(literal("add")
                            .then(argument("maxCoins", IntegerArgumentType.integer(-1))
                                    .then(argument("maxGems", IntegerArgumentType.integer(-1))
                                            .then(argument("itemName", StringArgumentType.greedyString())
                                                    .executes(context -> {
                                                        int coins = IntegerArgumentType.getInteger(context, "maxCoins");
                                                        int gems = IntegerArgumentType.getInteger(context, "maxGems");
                                                        String name = StringArgumentType.getString(context, "itemName");
                                                        config.targets.put(name, new SniperConfig.TargetCriteria(coins, gems));
                                                        config.save();
                                                        context.getSource().sendFeedback(Text.of("§a[GTS Sniper] Saved: " + name));
                                                        return 1;
                                                    })
                                            )
                                    )
                            )
                    )
                    .then(literal("remove").then(argument("itemName", StringArgumentType.greedyString())
                                    .executes(context -> {
                                        String name = StringArgumentType.getString(context, "itemName");
                                        if (config.targets.remove(name) != null) {
                                            config.save();
                                            context.getSource().sendFeedback(Text.of("§c[GTS Sniper] Removed: " + name));
                                        } else {
                                            context.getSource().sendFeedback(Text.of("§cItem not found."));
                                        }
                                        return 1;
                                    })
                            )
                    )
                    .then(literal("clearqueue").executes(context -> {
                        dealQueue.clear();
                        context.getSource().sendFeedback(Text.of("§c[GTS Sniper] Queue Cleared."));
                        return 1;
                    }))
            );
        });
    }

    private void registerKeybinds() {
        buyKey = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.gtssniper.buy", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_B, "category.gtssniper"));
        rejectKey = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.gtssniper.reject", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_N, "category.gtssniper"));
    }

    private void registerEvents() {
        ClientReceiveMessageEvents.GAME.register((message, overlay) -> {
            if (overlay) return;
            Matcher matcher = GTS_PATTERN.matcher(message.getString());
            if (matcher.find()) {
                checkDeal(matcher.group(1), matcher.group(2).trim(), matcher.group(3));
            }
        });

        HudRenderCallback.EVENT.register((drawContext, renderTickCounter) -> {
            if (isAutoMode) {
                renderAutoModeStatus(drawContext);
            }

            if (currentState == SniperState.FOUND_DEAL && currentDeal != null) {
                renderAlert(drawContext);
            } else if (!dealQueue.isEmpty()) {
                renderQueueIndicator(drawContext);
            }
        });

        ClientTickEvents.END_CLIENT_TICK.register(this::handleTick);
    }

    private void checkDeal(String seller, String itemName, String priceRaw) {
        String lowerItem = itemName.toLowerCase();
        if (isJunkItem(lowerItem)) return;
        String lowerPrice = priceRaw.toLowerCase().replace(",", "");

        boolean isCoins = lowerPrice.contains("coin") || lowerPrice.contains("$");
        boolean isGems = lowerPrice.contains("gem");

        int priceValue = 0;
        try {
            priceValue = Integer.parseInt(lowerPrice.replaceAll("[^0-9]", ""));
        } catch (NumberFormatException e) { return; }

        for (Map.Entry<String, SniperConfig.TargetCriteria> entry : config.targets.entrySet()) {
            if (lowerItem.contains(entry.getKey().toLowerCase())) {
                SniperConfig.TargetCriteria criteria = entry.getValue();
                boolean match = (isCoins && criteria.maxCoins != -1 && priceValue <= criteria.maxCoins) ||
                        (isGems && criteria.maxGems != -1 && priceValue <= criteria.maxGems);

                if (match) {
                    dealQueue.add(new SniperDeal(seller, entry.getKey(), priceRaw));

                    MinecraftClient client = MinecraftClient.getInstance();
                    if (client.player != null) {
                        client.player.sendMessage(Text.of("§a§lSNIPER MATCH: " + itemName + " (" + priceRaw + ") §7[Queued: " + dealQueue.size() + "]"), false);
                    }
                    return;
                }
            }
        }
    }

    private void renderAutoModeStatus(DrawContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        int width = client.getWindow().getScaledWidth();
        String text = "§a§l[AUTO SNIPER ACTIVE]";
        context.drawCenteredTextWithShadow(client.textRenderer, Text.of(text), width / 2, 10, 0xFFFFFF);
    }

    private void renderAlert(DrawContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        int width = client.getWindow().getScaledWidth();
        int height = client.getWindow().getScaledHeight();

        String alert = "§c§lDEAL FOUND! §f" + currentDeal.itemName + " (" + currentDeal.priceRaw + ")";

        // Show updated prompt based on delay
        String prompt;
        if (isAutoMode) {
            // Show countdown if waiting
            if (actionDelay > 0) {
                // Convert ticks to seconds roughly (delay / 20)
                double seconds = actionDelay / 20.0;
                prompt = "§eAuto-Buying in " + String.format("%.1f", seconds) + "s...";
            } else {
                prompt = "§eAuto-Buying...";
            }
        } else {
            prompt = "Buy: §a[B]   §fReject: §c[N]";
        }

        String queueInfo = dealQueue.isEmpty() ? "" : "§7(+" + dealQueue.size() + " more in queue)";

        context.drawCenteredTextWithShadow(client.textRenderer, Text.of(alert), width / 2, height / 2 - 25, 0xFFFFFF);
        context.drawCenteredTextWithShadow(client.textRenderer, Text.of(prompt), width / 2, height / 2 - 15, 0xFFFFFF);
        if (!queueInfo.isEmpty()) {
            context.drawCenteredTextWithShadow(client.textRenderer, Text.of(queueInfo), width / 2, height / 2 - 5, 0xAAAAAA);
        }
    }

    private void renderQueueIndicator(DrawContext context) {
        context.drawTextWithShadow(MinecraftClient.getInstance().textRenderer, Text.of("§aQueued Deals: " + dealQueue.size()), 5, 5, 0xFFFFFF);
    }

    private void handleTick(MinecraftClient client) {
        if (client.player == null) return;

        // --- QUEUE PROCESSOR ---
        if (currentState == SniperState.IDLE && !dealQueue.isEmpty()) {
            currentDeal = dealQueue.poll();
            currentState = SniperState.FOUND_DEAL;

            // IF AUTO MODE: Set delay to 20 ticks (1.0 Seconds)
            if (isAutoMode) {
                actionDelay = 20;
            }
            return;
        }

        // --- DEAL HANDLING ---
        if (currentState == SniperState.FOUND_DEAL) {

            if (actionDelay > 0) { actionDelay--; return; }

            if (isAutoMode || buyKey.isPressed()) {
                client.player.networkHandler.sendChatCommand("gts search player " + currentDeal.seller);
                currentState = SniperState.SEARCHING;
                actionDelay = 15;
                buyKey.setPressed(false);
            } else if (rejectKey.isPressed()) {
                finishDeal(client, "§cDeal rejected.");
                rejectKey.setPressed(false);
            }
            return;
        }

        if (actionDelay > 0) { actionDelay--; return; }

        if (client.currentScreen instanceof GenericContainerScreen containerScreen) {

            if (currentState == SniperState.SEARCHING) {
                int slotToClick = -1;
                String target = currentDeal.itemName.toLowerCase();
                boolean isShinyHunt = target.startsWith("shiny ");
                String baseName = isShinyHunt ? target.replace("shiny ", "").trim() : target;

                for (Slot slot : containerScreen.getScreenHandler().slots) {
                    if (!slot.hasStack()) continue;

                    ItemStack stack = slot.getStack();
                    String stackName = stack.getName().getString().toLowerCase().trim();

                    if (stackName.contains(baseName)) {
                        if (isJunkItem(stackName) && !baseName.contains("plush")) {
                            continue;
                        }

                        if (isShinyHunt) {
                            if (isShiny(client, stack)) {
                                slotToClick = slot.id;
                                break;
                            } else {
                                System.out.println("[GTS Sniper] Matched Name '" + stackName + "' but Shiny check failed.");
                            }
                        } else {
                            slotToClick = slot.id;
                            break;
                        }
                    }
                }

                if (slotToClick != -1) {
                    clickSlot(client, containerScreen, slotToClick);
                    currentState = SniperState.CONFIRMING;
                    actionDelay = 10;
                }
            }
            else if (currentState == SniperState.CONFIRMING) {
                int slotToClick = -1;
                for (Slot slot : containerScreen.getScreenHandler().slots) {
                    if (slot.hasStack() && slot.getStack().getItem() == Items.LIME_STAINED_GLASS_PANE) {
                        slotToClick = slot.id; break;
                    }
                }
                if (slotToClick != -1) {
                    clickSlot(client, containerScreen, slotToClick);
                    finishDeal(client, "§aAttempted purchase.");
                    client.setScreen(null);
                }
            }
        }
    }

    private void finishDeal(MinecraftClient client, String message) {
        currentState = SniperState.IDLE;
        currentDeal = null;
        if (message != null) client.player.sendMessage(Text.of(message), true);
    }

    private boolean isJunkItem(String name) {
        return name.contains("plush");
    }

    private boolean isShiny(MinecraftClient client, ItemStack stack) {
        List<Text> tooltip = stack.getTooltip(Item.TooltipContext.DEFAULT, client.player, TooltipType.BASIC);
        for (Text line : tooltip) {
            if (line.getString().toLowerCase().contains("shiny")) return true;
        }
        String rawData = stack.getComponents().toString().toLowerCase();
        return rawData.contains("shiny");
    }

    private void clickSlot(MinecraftClient client, GenericContainerScreen screen, int slotId) {
        client.interactionManager.clickSlot(screen.getScreenHandler().syncId, slotId, 0, SlotActionType.PICKUP, client.player);
    }
}