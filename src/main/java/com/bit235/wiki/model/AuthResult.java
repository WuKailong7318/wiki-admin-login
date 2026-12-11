/*
 * BIT235 Object Oriented Programming - Assessment 2 Part A
 * Student: Wu Kailong (S1580792), Class IT1
 *
 * Outcome of an authentication attempt.
 * An enum is used instead of a boolean so that the controller can react to
 * different failure reasons (missing input versus wrong credentials).
 */
package com.bit235.wiki.model;

public enum AuthResult {

    /** Username and password both matched the stored account. */
    SUCCESS,

    /** One or both fields were left empty or contained only spaces. */
    EMPTY_INPUT,

    /** Input was provided but did not match the stored account. */
    INVALID_CREDENTIALS
}
