package com.andresmarnez.tournamentmanagementserviceapi.exception;

public class TournamentManagementServiceException extends Exception{

    private final ErrorType errorType;

    public TournamentManagementServiceException(Exception e, ErrorType errorType){
        super(e);
        this.errorType = errorType;
    }

    public ErrorType getErrorType() {
        return errorType;
    }
}
