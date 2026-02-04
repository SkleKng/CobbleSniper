package com.example.gtssniper;

public enum SniperState {
    IDLE,           // Listening to chat
    FOUND_DEAL,     // Deal found, waiting for user input
    SEARCHING,      // User clicked buy, waiting for search GUI
    CONFIRMING      // Clicked item, waiting for confirm GUI
}