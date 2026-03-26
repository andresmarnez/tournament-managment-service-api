package com.andresmarnez.tournamentmanagementserviceapi.exception;

public class UserResourceException extends TournamentManagementServiceException {

    public UserResourceException(Exception e, ErrorType errorType) {
        super(e, errorType);
    }
}
