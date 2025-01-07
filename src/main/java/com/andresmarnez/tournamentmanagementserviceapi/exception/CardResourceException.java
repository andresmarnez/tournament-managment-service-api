package com.andresmarnez.tournamentmanagementserviceapi.exception;

public class CardResourceException extends TournamentManagementServiceException{

    public CardResourceException(Exception e, ErrorType errorType) {
        super(e, errorType);
    }
}
