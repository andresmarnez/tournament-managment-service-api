package com.andresmarnez.tournamentmanagementserviceapi.requests;

import com.andresmarnez.tournamentmanagementserviceapi.exception.ErrorType;
import com.andresmarnez.tournamentmanagementserviceapi.exception.TournamentManagementServiceException;
import com.andresmarnez.tournamentmanagementserviceapi.model.Money;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@AllArgsConstructor
@NoArgsConstructor
public class CardFilters {

    public String name;
    public String manaCost;
    public Money price;
    public String text;

    public static CardFilters valueOf(String string) throws TournamentManagementServiceException {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            return objectMapper.readValue(string, CardFilters.class);
        } catch (Exception e) {
            throw new TournamentManagementServiceException(e, ErrorType.VALIDATION_ERROR);
        }
    }
}
