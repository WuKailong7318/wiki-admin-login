/*
 * BIT235 Object Oriented Programming - Assessment 2 Part A
 * Student: Wu Kailong (S1580792), Class IT1
 *
 * Controller layer of the login feature.
 * It maps HTTP requests to view names, hands the submitted data to the service,
 * and selects the page that should be rendered. No validation logic is kept here.
 */
package com.bit235.wiki.controller;

import com.bit235.wiki.model.AuthResult;
import com.bit235.wiki.model.LoginCredentials;
import com.bit235.wiki.service.AuthenticationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpSession;

@Controller
public class LoginController {

    /** Attribute name used to keep the signed-in administrator in the HTTP session. */
    private static final String SESSION_USER = "signedInUser";

    private final AuthenticationService authenticationService;

    /**
     * Constructor injection: Spring supplies the service bean declared with @Service,
     * which keeps the controller testable and free of manual lookups.
     */
    public LoginController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    /**
     * Shows the login screen when the user opens the application root or /login.
     * An empty model object is added so the form fields start blank.
     *
     * @param model      the model passed to the view
     * @param loggedOut  optional logout flag, used to show a short notice
     * @return the logical view name "login"
     */
    @GetMapping({"/", "/login"})
    public String showLoginPage(
            Model model,
            @RequestParam(value = "loggedOut", required = false) String loggedOut) {

        model.addAttribute("loginForm", new LoginCredentials());

        // Only add the notice when the request actually came from a logout
        if (loggedOut != null) {
            model.addAttribute("notice", "You have been signed out.");
        }

        return "login";
    }

    /**
     * Handles the form submission. The data is validated by the service, and the
     * result decides which view is returned to the browser.
     *
     * @param loginForm the object populated from the form fields
     * @param model     the model passed to the error view
     * @param session   the HTTP session used to remember a successful sign-in
     * @return a redirect to the welcome page on success, otherwise the error view
     */
    @PostMapping("/login")
    public String processLogin(@ModelAttribute("loginForm") LoginCredentials loginForm,
                               Model model,
                               HttpSession session) {

        AuthResult result = authenticationService.authenticate(loginForm);

        if (result == AuthResult.SUCCESS) {
            // Store only the username; the password is never kept after validation
            session.setAttribute(SESSION_USER, loginForm.getUsername().trim());

            // Redirect (not forward) so that a browser refresh does not repost the form
            return "redirect:/welcome";
        }

        // Map each failure reason to a message that the error view can display
        if (result == AuthResult.EMPTY_INPUT) {
            model.addAttribute("errorTitle", "Missing information");
            model.addAttribute("errorMessage",
                    "Please enter both a username and a password.");
        } else {
            model.addAttribute("errorTitle", "Authentication failed");
            model.addAttribute("errorMessage",
                    "The username or password you entered is incorrect.");
            model.addAttribute("attemptedUsername", loginForm.getUsername());
        }

        return "login-error";
    }

    /**
     * Shows the welcome page to a signed-in administrator and blocks direct access
     * for anybody who has no active session.
     *
     * @param session the current HTTP session
     * @param model   the model passed to the welcome view
     * @return the welcome view, or a redirect to the login page
     */
    @GetMapping("/welcome")
    public String showWelcomePage(HttpSession session, Model model) {

        Object username = session.getAttribute(SESSION_USER);

        if (username == null) {
            return "redirect:/login";
        }

        model.addAttribute("username", username);
        return "welcome";
    }

    /**
     * Ends the session and returns the user to the login screen with a notice.
     *
     * @param session the session to invalidate
     * @return a redirect to the login page
     */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login?loggedOut=true";
    }
}
