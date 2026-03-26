package com.andresmarnez.tournamentmanagementserviceapi.model.card;

public enum Color {
    B("BLACK"),
    G("GREEN"),
    R("RED"),
    U("BLUE"),
    W("WHITE");

    private final String colorName;

    Color(String colorName) {
        this.colorName = colorName;
    }

    public String getColorName() {
        return colorName;
    }
}
