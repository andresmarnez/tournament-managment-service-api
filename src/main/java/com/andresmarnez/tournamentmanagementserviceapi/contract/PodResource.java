package com.andresmarnez.tournamentmanagementserviceapi.contract;

import com.andresmarnez.tournamentmanagementserviceapi.exception.PodResourceException;
import com.andresmarnez.tournamentmanagementserviceapi.model.pod.Pod;
import com.andresmarnez.tournamentmanagementserviceapi.model.pod.PodId;
import com.andresmarnez.tournamentmanagementserviceapi.requests.pod.CreatePodRequest;
import com.andresmarnez.tournamentmanagementserviceapi.requests.pod.SubmitPodResultRequest;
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

@Path("/tournaments/{tournamentId}/rounds/{roundId}/pods")
@Secured
public interface PodResource {

    @GET
    @Path("/")
    @Produces(MediaType.APPLICATION_JSON)
    List<Pod> getPodsForRound(
        @PathParam("tournamentId") UUID tournamentId,
        @PathParam("roundId") UUID roundId
    ) throws PodResourceException;

    @GET
    @Path("/{podId}")
    @Produces(MediaType.APPLICATION_JSON)
    Pod getPodById(
        @PathParam("tournamentId") UUID tournamentId,
        @PathParam("roundId") UUID roundId,
        @PathParam("podId") UUID podId
    ) throws PodResourceException;

    @POST
    @Path("/")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Secured(Role.ADMIN)
    PodId createPod(
        @PathParam("tournamentId") UUID tournamentId,
        @PathParam("roundId") UUID roundId,
        @Valid CreatePodRequest request
    ) throws PodResourceException;

    /**
     * Submits the game result for a pod.
     * Valid outcomes: 1 WIN + 3 LOSS, or 4 DRAW (CEDH Commander rules).
     */
    @PUT
    @Path("/{podId}/result")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Secured(Role.ADMIN)
    Pod submitResult(
        @PathParam("tournamentId") UUID tournamentId,
        @PathParam("roundId") UUID roundId,
        @PathParam("podId") UUID podId,
        @Valid SubmitPodResultRequest request
    ) throws PodResourceException;
}
