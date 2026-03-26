package com.andresmarnez.tournamentmanagementserviceapi.requests.pod;

import com.andresmarnez.tournamentmanagementserviceapi.model.game.GameOutcome;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;
import java.util.UUID;

/**
 * Submits the result for a pod.
 *
 * Valid outcome combinations (CEDH Commander rules):
 *   - Exactly 1 WIN  + 3 LOSS entries
 *   - Exactly 4 DRAW entries (time-out draw)
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SubmitPodResultRequest {

    /** Map of playerId → GameOutcome for all 4 players. */
    @NotNull
    @Size(min = 4, max = 4)
    private Map<UUID, GameOutcome> results;
}
