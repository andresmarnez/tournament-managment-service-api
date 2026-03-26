package com.andresmarnez.tournamentmanagementserviceapi.requests.pod;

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
public class CreatePodRequest {

    private int tableNumber;
    /** UUIDs of exactly 4 players to seat at this pod. */
    @NotNull
    @Size(min = 4, max = 4, message = "A CEDH pod must have exactly 4 players")
    private List<UUID> playerIds;
}
