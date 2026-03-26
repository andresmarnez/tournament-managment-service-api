package com.andresmarnez.tournamentmanagementserviceapi.exception;

public class PodResourceException extends TournamentManagementServiceException {

    public PodResourceException(Exception e, ErrorType errorType) {
        super(e, errorType);
    }
}
