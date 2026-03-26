package com.andresmarnez.tournamentmanagementserviceapi.requests.tournament;

import com.andresmarnez.tournamentmanagementserviceapi.model.tournament.TournamentFormat;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateTournamentRequest {

    @NotNull
    private String name;
    private String description;
    @NotNull
    private TournamentFormat format;
    @Min(4)
    private int maxPlayers;
    @Min(1)
    private int totalRounds;
}
