package com.andresmarnez.tournamentmanagementserviceapi.model.deck;

import com.andresmarnez.tournamentmanagementserviceapi.model.CardId;
import com.andresmarnez.tournamentmanagementserviceapi.model.user.UserId;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Deck {

    @NotNull
    private DeckId deckId;
    @NotNull
    private UserId ownerId;
    @NotNull
    private String name;
    /** The commander card(s) — 1 for mono-commander, 2 for partner commanders. */
    @NotNull
    private List<CardId> commanderIds;
    @NotNull
    private List<CardId> cardIds;
}
