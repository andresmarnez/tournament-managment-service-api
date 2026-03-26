package com.andresmarnez.tournamentmanagementserviceapi.model.deck;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeckId {
    private UUID uuid;
}
