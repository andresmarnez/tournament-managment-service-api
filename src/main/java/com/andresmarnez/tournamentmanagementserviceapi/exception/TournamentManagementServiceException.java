package com.andresmarnez.tournamentmanagementserviceapi.exception;

import lombok.Getter;

@Getter
public class TournamentManagementServiceException extends Exception{

    private final ErrorType errorType;

    public TournamentManagementServiceException(Exception e, ErrorType errorType){
        super(e);
        this.errorType = errorType;
    }

}
