package com.andresmarnez.tournamentmanagementserviceapi.contract;

import com.andresmarnez.tournamentmanagementserviceapi.exception.CardResourceException;
import com.andresmarnez.tournamentmanagementserviceapi.model.Card;
import com.andresmarnez.tournamentmanagementserviceapi.model.CardId;
import com.andresmarnez.tournamentmanagementserviceapi.requests.CardFilters;
import com.andresmarnez.tournamentmanagementserviceapi.requests.CreateCardRequest;
import jakarta.validation.Valid;
import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;
import java.util.UUID;

@ApplicationPath("/cards")
public interface CardResource {

    @GET
    @Path("/all")
    @Produces(MediaType.APPLICATION_JSON)
    List<Card> getAllCards() throws CardResourceException;

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    Card getCardsById(@PathParam("id") UUID uuid) throws CardResourceException;

    @POST
    @Path("/")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    CardId saveCard(@Valid CreateCardRequest card) throws CardResourceException;
}
