package com.andresmarnez.tournamentmanagementserviceapi.requests;

import com.andresmarnez.tournamentmanagementserviceapi.model.Money;
import com.andresmarnez.tournamentmanagementserviceapi.model.card.Color;
import com.andresmarnez.tournamentmanagementserviceapi.model.card.Subtype;
import com.andresmarnez.tournamentmanagementserviceapi.model.card.Supertype;
import com.andresmarnez.tournamentmanagementserviceapi.model.card.Type;
import jakarta.validation.Valid;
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
public class CreateCardRequest {

    @NotNull
    public String name;
    @NotNull
    public Set<Supertype> supertypes;
    @NotNull
    public Set<Type> types;
    @NotNull
    public Set<Subtype> subtypes;
    @NotNull
    public Set<Color> colorIdentity;
    @NotNull
    public Map<Color, Integer> manaCost;
    public Money price;
    @NotNull
    public String text;
    public String imageUrl;
}
