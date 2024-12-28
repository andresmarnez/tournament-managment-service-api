package com.andresmarnez.tournamentmanagementserviceapi.responses;

import com.andresmarnez.tournamentmanagementserviceapi.model.Card;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CardResponse {

    @NotNull
    public List<Card> cardList;
}
