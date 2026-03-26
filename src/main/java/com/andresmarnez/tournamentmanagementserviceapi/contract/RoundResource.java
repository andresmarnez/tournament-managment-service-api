package com.andresmarnez.tournamentmanagementserviceapi.contract;

import com.andresmarnez.tournamentmanagementserviceapi.exception.RoundResourceException;
import com.andresmarnez.tournamentmanagementserviceapi.model.round.Round;
import com.andresmarnez.tournamentmanagementserviceapi.model.round.RoundId;
import com.andresmarnez.tournamentmanagementserviceapi.requests.round.CreateRoundRequest;
import com.andresmarnez.tournamentmanagementserviceapi.security.Secured;
import com.andresmarnez.tournamentmanagementserviceapi.model.user.Role;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;
import java.util.UUID;

@Path("/tournaments/{tournamentId}/rounds")
@Secured
public interface RoundResource {

    @GET
    @Path("/")
    @Produces(MediaType.APPLICATION_JSON)
    List<Round> getRounds(@PathParam("tournamentId") UUID tournamentId) throws RoundResourceException;

    @GET
    @Path("/{roundId}")
    @Produces(MediaType.APPLICATION_JSON)
    Round getRoundById(
        @PathParam("tournamentId") UUID tournamentId,
        @PathParam("roundId") UUID roundId
    ) throws RoundResourceException;

    @POST
    @Path("/")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Secured(Role.ADMIN)
    RoundId createRound(
        @PathParam("tournamentId") UUID tournamentId,
        @Valid CreateRoundRequest request
    ) throws RoundResourceException;

    @PUT
    @Path("/{roundId}/start")
    @Produces(MediaType.APPLICATION_JSON)
    @Secured(Role.ADMIN)
    Round startRound(
        @PathParam("tournamentId") UUID tournamentId,
        @PathParam("roundId") UUID roundId
    ) throws RoundResourceException;

    @PUT
    @Path("/{roundId}/complete")
    @Produces(MediaType.APPLICATION_JSON)
    @Secured(Role.ADMIN)
    Round completeRound(
        @PathParam("tournamentId") UUID tournamentId,
        @PathParam("roundId") UUID roundId
    ) throws RoundResourceException;
}
