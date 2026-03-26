package com.andresmarnez.tournamentmanagementserviceapi.contract;

import com.andresmarnez.tournamentmanagementserviceapi.exception.DeckResourceException;
import com.andresmarnez.tournamentmanagementserviceapi.model.deck.Deck;
import com.andresmarnez.tournamentmanagementserviceapi.model.deck.DeckId;
import com.andresmarnez.tournamentmanagementserviceapi.requests.deck.CreateDeckRequest;
import com.andresmarnez.tournamentmanagementserviceapi.requests.deck.UpdateDeckRequest;
import com.andresmarnez.tournamentmanagementserviceapi.security.Secured;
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

@Path("/decks")
@Secured
public interface DeckResource {

    @GET
    @Path("/")
    @Produces(MediaType.APPLICATION_JSON)
    List<Deck> getMyDecks() throws DeckResourceException;

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    Deck getDeckById(@PathParam("id") UUID id) throws DeckResourceException;

    @POST
    @Path("/")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    DeckId createDeck(@Valid CreateDeckRequest request) throws DeckResourceException;

    @PUT
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    Deck updateDeck(@PathParam("id") UUID id, @Valid UpdateDeckRequest request) throws DeckResourceException;

    @DELETE
    @Path("/{id}")
    void deleteDeck(@PathParam("id") UUID id) throws DeckResourceException;
}
