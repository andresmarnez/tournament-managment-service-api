package com.andresmarnez.tournamentmanagementserviceapi.model.round;

import com.andresmarnez.tournamentmanagementserviceapi.model.tournament.TournamentId;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Round {

    @NotNull
    private RoundId roundId;
    @NotNull
    private TournamentId tournamentId;
    @NotNull
    private int roundNumber;
    @NotNull
    private RoundStatus status;
    private Instant startedAt;
    private Instant completedAt;
}
