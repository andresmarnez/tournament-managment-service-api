package com.andresmarnez.tournamentmanagementserviceapi.security;

import com.andresmarnez.tournamentmanagementserviceapi.model.user.Role;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a resource method or class as requiring authentication.
 * Optionally restricts access to specific roles.
 */
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface Secured {
    Role[] value() default {};
}
