package com.andresmarnez.tournamentmanagementserviceapi.requests.tournament;

import com.andresmarnez.tournamentmanagementserviceapi.model.tournament.TournamentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateTournamentRequest {

    private String name;
    private String description;
    private TournamentStatus status;
    private Integer maxPlayers;
    private Integer totalRounds;
}
