package com.andresmarnez.tournamentmanagementserviceapi.model.pod;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PodId {
    private UUID uuid;
}
