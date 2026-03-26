package com.andresmarnez.tournamentmanagementserviceapi.requests.deck;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateDeckRequest {

    @NotNull
    private String name;
    /** 1 commander, or 2 for partner commanders. */
    @NotNull
    @Size(min = 1, max = 2, message = "A Commander deck must have 1 or 2 commanders")
    private List<UUID> commanderIds;
    @NotNull
    private List<UUID> cardIds;
}
