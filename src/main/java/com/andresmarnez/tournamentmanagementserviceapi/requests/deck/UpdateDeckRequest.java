package com.andresmarnez.tournamentmanagementserviceapi.requests.deck;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateDeckRequest {

    private String name;
    private List<UUID> commanderIds;
    private List<UUID> cardIds;
}
