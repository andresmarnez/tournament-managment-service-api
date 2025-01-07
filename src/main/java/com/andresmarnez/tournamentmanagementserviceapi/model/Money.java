package com.andresmarnez.tournamentmanagementserviceapi.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Money {
    private Double amount;
    private String currency;
}
