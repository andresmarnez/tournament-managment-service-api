package com.andresmarnez.tournamentmanagementserviceapi.contract;

import com.andresmarnez.tournamentmanagementserviceapi.exception.CardResourceException;
import com.andresmarnez.tournamentmanagementserviceapi.model.CardId;
import com.andresmarnez.tournamentmanagementserviceapi.requests.CardFilters;
import com.andresmarnez.tournamentmanagementserviceapi.requests.CreateCardRequest;
import com.andresmarnez.tournamentmanagementserviceapi.responses.CardResponse;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.UUID;

@ApplicationPath("/cards")
public interface CardResource {

    @GET
    @Path("/all")
    @Produces(MediaType.APPLICATION_JSON)
    CardResponse getAllCards() throws CardResourceException;

    @GET
    @Path("/{cardFilters}")
    @Produces(MediaType.APPLICATION_JSON)
    CardResponse getCardsById(@PathParam("cardFilters") CardFilters cardFilters) throws CardResourceException;

    @POST
    @Path("/")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    CardId saveCard(@Valid CreateCardRequest card) throws CardResourceException;
}
