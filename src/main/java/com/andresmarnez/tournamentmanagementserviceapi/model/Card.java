package com.andresmarnez.tournamentmanagementserviceapi.model;

import jakarta.validation.constraints.NotNull;

public class Card {

    @NotNull
    public String name;
    @NotNull
    public String manaCost;
    public Money price;
    @NotNull
    public String text;
    public String imageUrl;
}
