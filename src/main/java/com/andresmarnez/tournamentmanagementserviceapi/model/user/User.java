package com.andresmarnez.tournamentmanagementserviceapi.model.user;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @NotNull
    private UserId userId;
    @NotNull
    private String username;
    @NotNull
    private String email;
    @NotNull
    private String displayName;
    @NotNull
    private Role role;
}
