package com.andresmarnez.tournamentmanagementserviceapi.application;

import com.andresmarnez.tournamentmanagementserviceapi.contract.AuthResource;
import com.andresmarnez.tournamentmanagementserviceapi.contract.CardResource;
import com.andresmarnez.tournamentmanagementserviceapi.contract.DeckResource;
import com.andresmarnez.tournamentmanagementserviceapi.contract.PodResource;
import com.andresmarnez.tournamentmanagementserviceapi.contract.RoundResource;
import com.andresmarnez.tournamentmanagementserviceapi.contract.StandingsResource;
import com.andresmarnez.tournamentmanagementserviceapi.contract.TournamentResource;
import com.andresmarnez.tournamentmanagementserviceapi.contract.UserResource;
import com.andresmarnez.tournamentmanagementserviceapi.security.AuthenticationFilter;
import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

import java.util.Set;

@ApplicationPath("/api/v1")
public class TournamentManagementApplication extends Application {

    @Override
    public Set<Class<?>> getClasses() {
        return Set.of(
            AuthResource.class,
            UserResource.class,
            TournamentResource.class,
            RoundResource.class,
            PodResource.class,
            StandingsResource.class,
            DeckResource.class,
            CardResource.class,
            AuthenticationFilter.class
        );
    }
}
