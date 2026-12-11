/*
 * BIT235 Object Oriented Programming - Assessment 2 Part A
 * Student: Wu Kailong (S1580792), Class IT1
 *
 * Model object that carries the data submitted on the login form.
 * Spring binds each request parameter to the matching field through @ModelAttribute,
 * so the controller receives one object instead of a long list of strings.
 */
package com.bit235.wiki.model;

public class LoginCredentials {

    /** Value typed into the "Username" text field. */
    private String username;

    /** Value typed into the "Password" field. */
    private String password;

    /**
     * No-argument constructor.
     * Required by Spring so that a blank object can be created before binding.
     */
    public LoginCredentials() {
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Readable form used only for debugging; the password is intentionally masked
     * so that it never appears in the console log.
     */
    @Override
    public String toString() {
        return "LoginCredentials{username='" + username + "', password='***'}";
    }
}
