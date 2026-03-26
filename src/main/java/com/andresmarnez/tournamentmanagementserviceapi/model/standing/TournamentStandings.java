package com.andresmarnez.tournamentmanagementserviceapi.model.standing;

import com.andresmarnez.tournamentmanagementserviceapi.model.tournament.TournamentId;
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
public class TournamentStandings {

    @NotNull
    private TournamentId tournamentId;
    @NotNull
    private List<Standing> standings;
    private int currentRound;
    private int totalRounds;
}
