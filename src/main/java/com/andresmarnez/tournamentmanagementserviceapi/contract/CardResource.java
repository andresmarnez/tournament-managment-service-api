package com.andresmarnez.tournamentmanagementserviceapi.contract;

import com.andresmarnez.tournamentmanagementserviceapi.requests.CardFilters;
import com.andresmarnez.tournamentmanagementserviceapi.responses.CardResponse;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.MediaType;

@ApplicationPath("/cards")
public interface CardResource {

    @GET
    @Path("/all")
    @Produces(MediaType.APPLICATION_JSON)
    CardResponse getAllCards();

    @GET
    @Path("/{cardFilters}")
    @Produces(MediaType.APPLICATION_JSON)
    CardResponse getCardById(@PathParam("cardFilters") CardFilters cardFilters);
}
