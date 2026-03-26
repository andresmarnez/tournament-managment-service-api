package com.andresmarnez.tournamentmanagementserviceapi.model.game;

import com.andresmarnez.tournamentmanagementserviceapi.model.user.UserId;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlayerResult {

    @NotNull
    private UserId playerId;
    @NotNull
    private GameOutcome outcome;
    private int points;

    public static PlayerResult of(UserId playerId, GameOutcome outcome) {
        return PlayerResult.builder()
            .playerId(playerId)
            .outcome(outcome)
            .points(ScoringRules.pointsFor(outcome))
            .build();
    }
}
