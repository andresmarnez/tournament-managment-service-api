package com.andresmarnez.tournamentmanagementserviceapi.model.pod;

import com.andresmarnez.tournamentmanagementserviceapi.model.game.PlayerResult;
import com.andresmarnez.tournamentmanagementserviceapi.model.round.RoundId;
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
public class Pod {

    @NotNull
    private PodId podId;
    @NotNull
    private RoundId roundId;
    private int tableNumber;
    /** Exactly 4 players per CEDH pod. */
    @NotNull
    private List<UserId> players;
    @NotNull
    private PodStatus status;
    /** Populated once the pod result is submitted. */
    private List<PlayerResult> results;
    private Instant completedAt;
}
