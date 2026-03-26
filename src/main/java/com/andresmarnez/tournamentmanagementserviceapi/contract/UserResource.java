package com.andresmarnez.tournamentmanagementserviceapi.contract;

import com.andresmarnez.tournamentmanagementserviceapi.exception.UserResourceException;
import com.andresmarnez.tournamentmanagementserviceapi.model.user.User;
import com.andresmarnez.tournamentmanagementserviceapi.requests.user.UpdateUserRequest;
import com.andresmarnez.tournamentmanagementserviceapi.security.Secured;
import com.andresmarnez.tournamentmanagementserviceapi.model.user.Role;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;
import java.util.UUID;

@Path("/users")
@Secured
public interface UserResource {

    @GET
    @Path("/")
    @Produces(MediaType.APPLICATION_JSON)
    @Secured(Role.ADMIN)
    List<User> getAllUsers() throws UserResourceException;

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    User getUserById(@PathParam("id") UUID id) throws UserResourceException;

    @PUT
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    User updateUser(@PathParam("id") UUID id, @Valid UpdateUserRequest request) throws UserResourceException;

    @DELETE
    @Path("/{id}")
    @Secured(Role.ADMIN)
    void deleteUser(@PathParam("id") UUID id) throws UserResourceException;
}
