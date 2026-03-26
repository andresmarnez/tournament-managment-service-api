package com.andresmarnez.tournamentmanagementserviceapi.contract;

import com.andresmarnez.tournamentmanagementserviceapi.exception.StandingsResourceException;
import com.andresmarnez.tournamentmanagementserviceapi.model.standing.Standing;
import com.andresmarnez.tournamentmanagementserviceapi.model.standing.TournamentStandings;
import com.andresmarnez.tournamentmanagementserviceapi.security.Secured;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.UUID;

@Path("/tournaments/{tournamentId}/standings")
@Secured
public interface StandingsResource {

    /**
     * Returns the full standings table for a tournament, ranked by total points.
     */
    @GET
    @Path("/")
    @Produces(MediaType.APPLICATION_JSON)
    TournamentStandings getStandings(@PathParam("tournamentId") UUID tournamentId) throws StandingsResourceException;

    /**
     * Returns the standing for a single player in a tournament.
     */
    @GET
    @Path("/players/{playerId}")
    @Produces(MediaType.APPLICATION_JSON)
    Standing getPlayerStanding(
        @PathParam("tournamentId") UUID tournamentId,
        @PathParam("playerId") UUID playerId
    ) throws StandingsResourceException;
}
