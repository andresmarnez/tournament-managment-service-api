package com.andresmarnez.tournamentmanagementserviceapi.contract;

import com.andresmarnez.tournamentmanagementserviceapi.exception.TournamentResourceException;
import com.andresmarnez.tournamentmanagementserviceapi.model.tournament.Tournament;
import com.andresmarnez.tournamentmanagementserviceapi.model.tournament.TournamentId;
import com.andresmarnez.tournamentmanagementserviceapi.requests.tournament.CreateTournamentRequest;
import com.andresmarnez.tournamentmanagementserviceapi.requests.tournament.UpdateTournamentRequest;
import com.andresmarnez.tournamentmanagementserviceapi.security.Secured;
import com.andresmarnez.tournamentmanagementserviceapi.model.user.Role;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;
import java.util.UUID;

@Path("/tournaments")
@Secured
public interface TournamentResource {

    @GET
    @Path("/")
    @Produces(MediaType.APPLICATION_JSON)
    List<Tournament> getAllTournaments() throws TournamentResourceException;

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    Tournament getTournamentById(@PathParam("id") UUID id) throws TournamentResourceException;

    @POST
    @Path("/")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Secured(Role.ADMIN)
    TournamentId createTournament(@Valid CreateTournamentRequest request) throws TournamentResourceException;

    @PUT
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Secured(Role.ADMIN)
    Tournament updateTournament(@PathParam("id") UUID id, @Valid UpdateTournamentRequest request) throws TournamentResourceException;

    @POST
    @Path("/{id}/register")
    @Produces(MediaType.APPLICATION_JSON)
    @Secured
    Tournament registerPlayer(@PathParam("id") UUID tournamentId) throws TournamentResourceException;

    @DELETE
    @Path("/{id}/register")
    @Produces(MediaType.APPLICATION_JSON)
    @Secured
    Tournament unregisterPlayer(@PathParam("id") UUID tournamentId) throws TournamentResourceException;

    @DELETE
    @Path("/{id}")
    @Secured(Role.ADMIN)
    void deleteTournament(@PathParam("id") UUID id) throws TournamentResourceException;
}
