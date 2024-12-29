package com.andresmarnez.tournamentmanagementserviceapi.responses;

import com.andresmarnez.tournamentmanagementserviceapi.model.Card;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@AllArgsConstructor
@NoArgsConstructor
public class CardResponse {

    @NotNull
    public List<Card> cardList;
}
