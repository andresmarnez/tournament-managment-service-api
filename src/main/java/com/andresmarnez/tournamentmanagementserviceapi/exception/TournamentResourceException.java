package com.andresmarnez.tournamentmanagementserviceapi.exception;

public class TournamentResourceException extends TournamentManagementServiceException {

    public TournamentResourceException(Exception e, ErrorType errorType) {
        super(e, errorType);
    }
}
