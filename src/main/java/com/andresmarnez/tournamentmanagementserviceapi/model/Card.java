package com.andresmarnez.tournamentmanagementserviceapi.model;

import com.andresmarnez.tournamentmanagementserviceapi.model.card.Color;
import jakarta.validation.constraints.NotNull;

import java.util.Map;
import java.util.Set;

public class Card {

    @NotNull
    public String name;
    @NotNull
    public Set<Color> colorIdentity;
    @NotNull
    public Map<Color, Integer> manaCost;
    public Money price;
    @NotNull
    public String text;
    public String imageUrl;
}
