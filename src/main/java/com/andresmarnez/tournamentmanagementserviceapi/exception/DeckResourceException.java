package com.andresmarnez.tournamentmanagementserviceapi.exception;

public class DeckResourceException extends TournamentManagementServiceException {

    public DeckResourceException(Exception e, ErrorType errorType) {
        super(e, errorType);
    }
}
