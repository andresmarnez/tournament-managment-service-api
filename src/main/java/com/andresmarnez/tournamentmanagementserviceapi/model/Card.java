package com.andresmarnez.tournamentmanagementserviceapi.model;

import com.andresmarnez.tournamentmanagementserviceapi.model.card.Color;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Map;
import java.util.Set;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Card {
    @NotNull
    public CardId cardId;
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
