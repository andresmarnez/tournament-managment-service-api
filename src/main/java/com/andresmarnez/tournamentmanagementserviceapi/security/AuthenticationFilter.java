package com.andresmarnez.tournamentmanagementserviceapi.security;

import com.andresmarnez.tournamentmanagementserviceapi.model.user.Role;
import jakarta.annotation.Priority;
import jakarta.ws.rs.Priorities;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.Provider;

import java.io.IOException;
import java.util.Arrays;

/**
 * JWT authentication filter.
 * Intercepts every request to endpoints annotated with {@link Secured}.
 * Validates the Bearer token from the Authorization header.
 * Implementation of actual JWT verification is injected at runtime.
 */
@Secured
@Provider
@Priority(Priorities.AUTHENTICATION)
public class AuthenticationFilter implements ContainerRequestFilter {

    private static final String BEARER_PREFIX = "Bearer ";

    @Override
    public void filter(ContainerRequestContext requestContext) throws IOException {
        Secured secured = requestContext.getUriInfo()
            .getMatchedResources()
            .stream()
            .map(r -> r.getClass().getAnnotation(Secured.class))
            .filter(a -> a != null)
            .findFirst()
            .orElse(null);

        if (secured == null) {
            return;
        }

        String authHeader = requestContext.getHeaderString(HttpHeaders.AUTHORIZATION);
        if (authHeader == null || !authHeader.startsWith(BEARER_PREFIX)) {
            abort(requestContext, Response.Status.UNAUTHORIZED, "Missing or invalid Authorization header");
            return;
        }

        String token = authHeader.substring(BEARER_PREFIX.length()).trim();
        if (!isValidToken(token)) {
            abort(requestContext, Response.Status.UNAUTHORIZED, "Invalid or expired token");
            return;
        }

        Role[] requiredRoles = secured.value();
        if (requiredRoles.length > 0 && !hasRequiredRole(token, requiredRoles)) {
            abort(requestContext, Response.Status.FORBIDDEN, "Insufficient permissions");
        }
    }

    /**
     * Validates the JWT token. To be replaced with a proper JWT library (e.g., java-jwt, nimbus-jose-jwt).
     */
    protected boolean isValidToken(String token) {
        return token != null && !token.isBlank();
    }

    /**
     * Extracts the role from the token and checks against the required roles.
     * To be replaced with proper JWT claims extraction.
     */
    protected boolean hasRequiredRole(String token, Role[] requiredRoles) {
        return true;
    }

    private void abort(ContainerRequestContext ctx, Response.Status status, String message) {
        ctx.abortWith(Response.status(status).entity(message).build());
    }
}
