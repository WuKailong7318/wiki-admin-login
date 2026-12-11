/*
 * BIT235 Object Oriented Programming - Assessment 2 Part A
 * Student: Wu Kailong (S1580792), Class IT1
 *
 * Service layer of the login feature.
 * All validation rules live here rather than in the controller, so the controller
 * only deals with web concerns and this class can be reused by other front ends.
 * Part A stores a single hard-coded account; Part B will replace it with a database.
 */
package com.bit235.wiki.service;

import com.bit235.wiki.model.AuthResult;
import com.bit235.wiki.model.LoginCredentials;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

    // Hard-coded administrator account for this stage of the assessment
    private static final String STORED_USERNAME = "wukailong";
    private static final String STORED_PASSWORD = "123";

    /**
     * Validates the submitted credentials and reports the outcome.
     *
     * @param credentials the object bound from the login form
     * @return SUCCESS, EMPTY_INPUT or INVALID_CREDENTIALS
     */
    public AuthResult authenticate(LoginCredentials credentials) {

        // Guard against a null object (for example when the request body is malformed)
        if (credentials == null) {
            return AuthResult.EMPTY_INPUT;
        }

        String username = credentials.getUsername();
        String password = credentials.getPassword();

        // Rule 1: both fields are mandatory; trim first so spaces alone count as empty
        if (isBlank(username) || isBlank(password)) {
            return AuthResult.EMPTY_INPUT;
        }

        // Rule 2: trimmed username and raw password must both match the stored account
        boolean usernameMatches = STORED_USERNAME.equals(username.trim());
        boolean passwordMatches = STORED_PASSWORD.equals(password);

        if (usernameMatches && passwordMatches) {
            return AuthResult.SUCCESS;
        }

        // Input was complete but incorrect, so report a credential failure
        return AuthResult.INVALID_CREDENTIALS;
    }

    /**
     * Helper that treats null, empty and space-only strings as blank.
     *
     * @param value the string to test
     * @return true when the value contains no visible characters
     */
    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
