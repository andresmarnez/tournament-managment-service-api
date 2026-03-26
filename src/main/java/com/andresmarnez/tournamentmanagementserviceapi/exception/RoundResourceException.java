package com.andresmarnez.tournamentmanagementserviceapi.exception;

public class RoundResourceException extends TournamentManagementServiceException {

    public RoundResourceException(Exception e, ErrorType errorType) {
        super(e, errorType);
    }
}
