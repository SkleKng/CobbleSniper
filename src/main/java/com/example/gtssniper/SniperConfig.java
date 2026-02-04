package com.example.gtssniper;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import net.fabricmc.loader.api.FabricLoader;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

public class SniperConfig {
    private static final File CONFIG_FILE = FabricLoader.getInstance().getConfigDir().resolve("gts_sniper.json").toFile();
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public Map<String, TargetCriteria> targets = new HashMap<>();

    public static class TargetCriteria {
        public int maxCoins;
        public int maxGems;

        public TargetCriteria(int maxCoins, int maxGems) {
            this.maxCoins = maxCoins;
            this.maxGems = maxGems;
        }
    }

    public SniperConfig() {
        // --- GEN 1 ---
        targets.put("Articuno", new TargetCriteria(-1, -1));
        targets.put("Shiny Articuno", new TargetCriteria(-1, -1));
        targets.put("Zapdos", new TargetCriteria(-1, -1));
        targets.put("Shiny Zapdos", new TargetCriteria(-1, -1));
        targets.put("Moltres", new TargetCriteria(-1, -1));
        targets.put("Shiny Moltres", new TargetCriteria(-1, -1));
        targets.put("Mewtwo", new TargetCriteria(-1, -1));
        targets.put("Shiny Mewtwo", new TargetCriteria(-1, -1));
        targets.put("Mew", new TargetCriteria(-1, -1));
        targets.put("Shiny Mew", new TargetCriteria(-1, -1));

        // --- GEN 2 ---
        targets.put("Raikou", new TargetCriteria(-1, -1));
        targets.put("Shiny Raikou", new TargetCriteria(-1, -1));
        targets.put("Entei", new TargetCriteria(-1, -1));
        targets.put("Shiny Entei", new TargetCriteria(-1, -1));
        targets.put("Suicune", new TargetCriteria(-1, -1));
        targets.put("Shiny Suicune", new TargetCriteria(-1, -1));
        targets.put("Lugia", new TargetCriteria(-1, -1));
        targets.put("Shiny Lugia", new TargetCriteria(-1, -1));
        targets.put("Ho-Oh", new TargetCriteria(-1, -1));
        targets.put("Shiny Ho-Oh", new TargetCriteria(-1, -1));
        targets.put("Celebi", new TargetCriteria(-1, -1));
        targets.put("Shiny Celebi", new TargetCriteria(-1, -1));

        // --- GEN 3 ---
        targets.put("Regirock", new TargetCriteria(-1, -1));
        targets.put("Shiny Regirock", new TargetCriteria(-1, -1));
        targets.put("Regice", new TargetCriteria(-1, -1));
        targets.put("Shiny Regice", new TargetCriteria(-1, -1));
        targets.put("Registeel", new TargetCriteria(-1, -1));
        targets.put("Shiny Registeel", new TargetCriteria(-1, -1));
        targets.put("Latias", new TargetCriteria(-1, -1));
        targets.put("Shiny Latias", new TargetCriteria(-1, -1));
        targets.put("Latios", new TargetCriteria(-1, -1));
        targets.put("Shiny Latios", new TargetCriteria(-1, -1));
        targets.put("Kyogre", new TargetCriteria(-1, -1));
        targets.put("Shiny Kyogre", new TargetCriteria(-1, -1));
        targets.put("Groudon", new TargetCriteria(-1, -1));
        targets.put("Shiny Groudon", new TargetCriteria(-1, -1));
        targets.put("Rayquaza", new TargetCriteria(-1, -1));
        targets.put("Shiny Rayquaza", new TargetCriteria(-1, -1));
        targets.put("Jirachi", new TargetCriteria(-1, -1));
        targets.put("Shiny Jirachi", new TargetCriteria(-1, -1));
        targets.put("Deoxys", new TargetCriteria(-1, -1));
        targets.put("Shiny Deoxys", new TargetCriteria(-1, -1));

        // --- GEN 4 ---
        targets.put("Uxie", new TargetCriteria(-1, -1));
        targets.put("Shiny Uxie", new TargetCriteria(-1, -1));
        targets.put("Mesprit", new TargetCriteria(-1, -1));
        targets.put("Shiny Mesprit", new TargetCriteria(-1, -1));
        targets.put("Azelf", new TargetCriteria(-1, -1));
        targets.put("Shiny Azelf", new TargetCriteria(-1, -1));
        targets.put("Dialga", new TargetCriteria(-1, -1));
        targets.put("Shiny Dialga", new TargetCriteria(-1, -1));
        targets.put("Palkia", new TargetCriteria(-1, -1));
        targets.put("Shiny Palkia", new TargetCriteria(-1, -1));
        targets.put("Heatran", new TargetCriteria(-1, -1));
        targets.put("Shiny Heatran", new TargetCriteria(-1, -1));
        targets.put("Regigigas", new TargetCriteria(-1, -1));
        targets.put("Shiny Regigigas", new TargetCriteria(-1, -1));
        targets.put("Giratina", new TargetCriteria(-1, -1));
        targets.put("Shiny Giratina", new TargetCriteria(-1, -1));
        targets.put("Cresselia", new TargetCriteria(-1, -1));
        targets.put("Shiny Cresselia", new TargetCriteria(-1, -1));
        targets.put("Phione", new TargetCriteria(-1, -1));
        targets.put("Shiny Phione", new TargetCriteria(-1, -1));
        targets.put("Manaphy", new TargetCriteria(-1, -1));
        targets.put("Shiny Manaphy", new TargetCriteria(-1, -1));
        targets.put("Darkrai", new TargetCriteria(-1, -1));
        targets.put("Shiny Darkrai", new TargetCriteria(-1, -1));
        targets.put("Shaymin", new TargetCriteria(-1, -1));
        targets.put("Shiny Shaymin", new TargetCriteria(-1, -1));
        targets.put("Arceus", new TargetCriteria(-1, -1));
        targets.put("Shiny Arceus", new TargetCriteria(-1, -1));

        // --- GEN 5 ---
        targets.put("Victini", new TargetCriteria(-1, -1));
        targets.put("Shiny Victini", new TargetCriteria(-1, -1));
        targets.put("Cobalion", new TargetCriteria(-1, -1));
        targets.put("Shiny Cobalion", new TargetCriteria(-1, -1));
        targets.put("Terrakion", new TargetCriteria(-1, -1));
        targets.put("Shiny Terrakion", new TargetCriteria(-1, -1));
        targets.put("Virizion", new TargetCriteria(-1, -1));
        targets.put("Shiny Virizion", new TargetCriteria(-1, -1));
        targets.put("Tornadus", new TargetCriteria(-1, -1));
        targets.put("Shiny Tornadus", new TargetCriteria(-1, -1));
        targets.put("Thundurus", new TargetCriteria(-1, -1));
        targets.put("Shiny Thundurus", new TargetCriteria(-1, -1));
        targets.put("Reshiram", new TargetCriteria(-1, -1));
        targets.put("Shiny Reshiram", new TargetCriteria(-1, -1));
        targets.put("Zekrom", new TargetCriteria(-1, -1));
        targets.put("Shiny Zekrom", new TargetCriteria(-1, -1));
        targets.put("Landorus", new TargetCriteria(-1, -1));
        targets.put("Shiny Landorus", new TargetCriteria(-1, -1));
        targets.put("Kyurem", new TargetCriteria(-1, -1));
        targets.put("Shiny Kyurem", new TargetCriteria(-1, -1));
        targets.put("Keldeo", new TargetCriteria(-1, -1));
        targets.put("Shiny Keldeo", new TargetCriteria(-1, -1));
        targets.put("Meloetta", new TargetCriteria(-1, -1));
        targets.put("Shiny Meloetta", new TargetCriteria(-1, -1));
        targets.put("Genesect", new TargetCriteria(-1, -1));
        targets.put("Shiny Genesect", new TargetCriteria(-1, -1));

        // --- GEN 6 ---
        targets.put("Xerneas", new TargetCriteria(-1, -1));
        targets.put("Shiny Xerneas", new TargetCriteria(-1, -1));
        targets.put("Yveltal", new TargetCriteria(-1, -1));
        targets.put("Shiny Yveltal", new TargetCriteria(-1, -1));
        targets.put("Zygarde", new TargetCriteria(-1, -1));
        targets.put("Shiny Zygarde", new TargetCriteria(-1, -1));
        targets.put("Diancie", new TargetCriteria(-1, -1));
        targets.put("Shiny Diancie", new TargetCriteria(-1, -1));
        targets.put("Hoopa", new TargetCriteria(-1, -1));
        targets.put("Shiny Hoopa", new TargetCriteria(-1, -1));
        targets.put("Volcanion", new TargetCriteria(-1, -1));
        targets.put("Shiny Volcanion", new TargetCriteria(-1, -1));

        // --- GEN 7 (Includes Ultra Beasts) ---
        targets.put("Type: Null", new TargetCriteria(-1, -1));
        targets.put("Shiny Type: Null", new TargetCriteria(-1, -1));
        targets.put("Silvally", new TargetCriteria(-1, -1));
        targets.put("Shiny Silvally", new TargetCriteria(-1, -1));
        targets.put("Tapu Koko", new TargetCriteria(-1, -1));
        targets.put("Shiny Tapu Koko", new TargetCriteria(-1, -1));
        targets.put("Tapu Lele", new TargetCriteria(-1, -1));
        targets.put("Shiny Tapu Lele", new TargetCriteria(-1, -1));
        targets.put("Tapu Bulu", new TargetCriteria(-1, -1));
        targets.put("Shiny Tapu Bulu", new TargetCriteria(-1, -1));
        targets.put("Tapu Fini", new TargetCriteria(-1, -1));
        targets.put("Shiny Tapu Fini", new TargetCriteria(-1, -1));
        targets.put("Cosmog", new TargetCriteria(-1, -1));
        targets.put("Shiny Cosmog", new TargetCriteria(-1, -1));
        targets.put("Cosmoem", new TargetCriteria(-1, -1));
        targets.put("Shiny Cosmoem", new TargetCriteria(-1, -1));
        targets.put("Solgaleo", new TargetCriteria(-1, -1));
        targets.put("Shiny Solgaleo", new TargetCriteria(-1, -1));
        targets.put("Lunala", new TargetCriteria(-1, -1));
        targets.put("Shiny Lunala", new TargetCriteria(-1, -1));
        targets.put("Nihilego", new TargetCriteria(-1, -1));
        targets.put("Shiny Nihilego", new TargetCriteria(-1, -1));
        targets.put("Buzzwole", new TargetCriteria(-1, -1));
        targets.put("Shiny Buzzwole", new TargetCriteria(-1, -1));
        targets.put("Pheromosa", new TargetCriteria(-1, -1));
        targets.put("Shiny Pheromosa", new TargetCriteria(-1, -1));
        targets.put("Xurkitree", new TargetCriteria(-1, -1));
        targets.put("Shiny Xurkitree", new TargetCriteria(-1, -1));
        targets.put("Celesteela", new TargetCriteria(-1, -1));
        targets.put("Shiny Celesteela", new TargetCriteria(-1, -1));
        targets.put("Kartana", new TargetCriteria(-1, -1));
        targets.put("Shiny Kartana", new TargetCriteria(-1, -1));
        targets.put("Guzzlord", new TargetCriteria(-1, -1));
        targets.put("Shiny Guzzlord", new TargetCriteria(-1, -1));
        targets.put("Necrozma", new TargetCriteria(-1, -1));
        targets.put("Shiny Necrozma", new TargetCriteria(-1, -1));
        targets.put("Magearna", new TargetCriteria(-1, -1));
        targets.put("Shiny Magearna", new TargetCriteria(-1, -1));
        targets.put("Marshadow", new TargetCriteria(-1, -1));
        targets.put("Shiny Marshadow", new TargetCriteria(-1, -1));
        targets.put("Poipole", new TargetCriteria(-1, -1));
        targets.put("Shiny Poipole", new TargetCriteria(-1, -1));
        targets.put("Naganadel", new TargetCriteria(-1, -1));
        targets.put("Shiny Naganadel", new TargetCriteria(-1, -1));
        targets.put("Stakataka", new TargetCriteria(-1, -1));
        targets.put("Shiny Stakataka", new TargetCriteria(-1, -1));
        targets.put("Blacephalon", new TargetCriteria(-1, -1));
        targets.put("Shiny Blacephalon", new TargetCriteria(-1, -1));
        targets.put("Zeraora", new TargetCriteria(-1, -1));
        targets.put("Shiny Zeraora", new TargetCriteria(-1, -1));
        targets.put("Meltan", new TargetCriteria(-1, -1));
        targets.put("Shiny Meltan", new TargetCriteria(-1, -1));
        targets.put("Melmetal", new TargetCriteria(-1, -1));
        targets.put("Shiny Melmetal", new TargetCriteria(-1, -1));

        // --- GEN 8 ---
        targets.put("Zacian", new TargetCriteria(-1, -1));
        targets.put("Shiny Zacian", new TargetCriteria(-1, -1));
        targets.put("Zamazenta", new TargetCriteria(-1, -1));
        targets.put("Shiny Zamazenta", new TargetCriteria(-1, -1));
        targets.put("Eternatus", new TargetCriteria(-1, -1));
        targets.put("Shiny Eternatus", new TargetCriteria(-1, -1));
        targets.put("Kubfu", new TargetCriteria(-1, -1));
        targets.put("Shiny Kubfu", new TargetCriteria(-1, -1));
        targets.put("Urshifu", new TargetCriteria(-1, -1));
        targets.put("Shiny Urshifu", new TargetCriteria(-1, -1));
        targets.put("Zarude", new TargetCriteria(-1, -1));
        targets.put("Shiny Zarude", new TargetCriteria(-1, -1));
        targets.put("Regieleki", new TargetCriteria(-1, -1));
        targets.put("Shiny Regieleki", new TargetCriteria(-1, -1));
        targets.put("Regidrago", new TargetCriteria(-1, -1));
        targets.put("Shiny Regidrago", new TargetCriteria(-1, -1));
        targets.put("Glastrier", new TargetCriteria(-1, -1));
        targets.put("Shiny Glastrier", new TargetCriteria(-1, -1));
        targets.put("Spectrier", new TargetCriteria(-1, -1));
        targets.put("Shiny Spectrier", new TargetCriteria(-1, -1));
        targets.put("Calyrex", new TargetCriteria(-1, -1));
        targets.put("Shiny Calyrex", new TargetCriteria(-1, -1));
        targets.put("Enamorus", new TargetCriteria(-1, -1));
        targets.put("Shiny Enamorus", new TargetCriteria(-1, -1));

        // --- GEN 9 ---
        targets.put("Wo-Chien", new TargetCriteria(-1, -1));
        targets.put("Shiny Wo-Chien", new TargetCriteria(-1, -1));
        targets.put("Chien-Pao", new TargetCriteria(-1, -1));
        targets.put("Shiny Chien-Pao", new TargetCriteria(-1, -1));
        targets.put("Ting-Lu", new TargetCriteria(-1, -1));
        targets.put("Shiny Ting-Lu", new TargetCriteria(-1, -1));
        targets.put("Chi-Yu", new TargetCriteria(-1, -1));
        targets.put("Shiny Chi-Yu", new TargetCriteria(-1, -1));
        targets.put("Koraidon", new TargetCriteria(-1, -1));
        targets.put("Shiny Koraidon", new TargetCriteria(-1, -1));
        targets.put("Miraidon", new TargetCriteria(-1, -1));
        targets.put("Shiny Miraidon", new TargetCriteria(-1, -1));
        targets.put("Okidogi", new TargetCriteria(-1, -1));
        targets.put("Shiny Okidogi", new TargetCriteria(-1, -1));
        targets.put("Munkidori", new TargetCriteria(-1, -1));
        targets.put("Shiny Munkidori", new TargetCriteria(-1, -1));
        targets.put("Fezandipiti", new TargetCriteria(-1, -1));
        targets.put("Shiny Fezandipiti", new TargetCriteria(-1, -1));
        targets.put("Ogerpon", new TargetCriteria(-1, -1));
        targets.put("Shiny Ogerpon", new TargetCriteria(-1, -1));
        targets.put("Terapagos", new TargetCriteria(-1, -1));
        targets.put("Shiny Terapagos", new TargetCriteria(-1, -1));
        targets.put("Pecharunt", new TargetCriteria(-1, -1));
        targets.put("Shiny Pecharunt", new TargetCriteria(-1, -1));
    }

    public static SniperConfig load() {
        if (!CONFIG_FILE.exists()) {
            SniperConfig config = new SniperConfig();
            config.save();
            return config;
        }
        try (FileReader reader = new FileReader(CONFIG_FILE)) {
            Type type = new TypeToken<SniperConfig>(){}.getType();
            return GSON.fromJson(reader, type);
        } catch (IOException e) {
            e.printStackTrace();
            return new SniperConfig();
        }
    }

    public void save() {
        try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
            GSON.toJson(this, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}