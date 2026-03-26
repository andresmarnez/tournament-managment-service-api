package com.andresmarnez.tournamentmanagementserviceapi.exception;

public class StandingsResourceException extends TournamentManagementServiceException {

    public StandingsResourceException(Exception e, ErrorType errorType) {
        super(e, errorType);
    }
}
