package com.andresmarnez.tournamentmanagementserviceapi.exception;

public class AuthResourceException extends TournamentManagementServiceException {

    public AuthResourceException(Exception e, ErrorType errorType) {
        super(e, errorType);
    }
}
