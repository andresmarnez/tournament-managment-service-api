package com.andresmarnez.tournamentmanagementserviceapi.model.standing;

import com.andresmarnez.tournamentmanagementserviceapi.model.tournament.TournamentId;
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
public class Standing {

    @NotNull
    private UserId playerId;
    @NotNull
    private TournamentId tournamentId;
    private int rank;
    private int totalPoints;
    private int wins;
    private int draws;
    private int losses;
    private int gamesPlayed;
}
