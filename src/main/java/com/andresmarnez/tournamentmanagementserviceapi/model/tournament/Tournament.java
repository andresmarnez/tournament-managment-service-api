package com.andresmarnez.tournamentmanagementserviceapi.model.tournament;

import com.andresmarnez.tournamentmanagementserviceapi.model.user.UserId;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Tournament {

    @NotNull
    private TournamentId tournamentId;
    @NotNull
    private String name;
    private String description;
    @NotNull
    private TournamentFormat format;
    @NotNull
    private TournamentStatus status;
    @NotNull
    private UserId organizerId;
    @NotNull
    private List<UserId> registeredPlayers;
    private int maxPlayers;
    private int totalRounds;
    @NotNull
    private Instant createdAt;
    private Instant startedAt;
    private Instant completedAt;
}
