package com.andresmarnez.tournamentmanagementserviceapi.contract;

import com.andresmarnez.tournamentmanagementserviceapi.exception.AuthResourceException;
import com.andresmarnez.tournamentmanagementserviceapi.model.auth.TokenPair;
import com.andresmarnez.tournamentmanagementserviceapi.model.user.User;
import com.andresmarnez.tournamentmanagementserviceapi.requests.auth.LoginRequest;
import com.andresmarnez.tournamentmanagementserviceapi.requests.auth.RefreshTokenRequest;
import com.andresmarnez.tournamentmanagementserviceapi.requests.auth.RegisterRequest;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/auth")
public interface AuthResource {

    @POST
    @Path("/register")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    User register(@Valid RegisterRequest request) throws AuthResourceException;

    @POST
    @Path("/login")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    TokenPair login(@Valid LoginRequest request) throws AuthResourceException;

    @POST
    @Path("/refresh")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    TokenPair refresh(@Valid RefreshTokenRequest request) throws AuthResourceException;

    @POST
    @Path("/logout")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    void logout(@Valid RefreshTokenRequest request) throws AuthResourceException;
}
