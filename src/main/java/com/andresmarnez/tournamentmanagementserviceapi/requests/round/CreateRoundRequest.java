package com.andresmarnez.tournamentmanagementserviceapi.requests.round;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateRoundRequest {

    @NotNull
    @Min(1)
    private int roundNumber;
}
