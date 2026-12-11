# Wiki Administrator Login

BIT235 Object Oriented Programming — Assessment 2 Part A
Student: Wu Kailong (S1580792), Class IT1

Repository: <https://github.com/WuKailong7318/wiki-admin-login>

A Spring Boot MVC application that presents a login screen to wiki administrators,
checks the submitted username and password against a hard-coded account, and returns
either a welcome page or an error page.

## Account used for testing

| Field | Value |
|---|---|
| Username | `wukailong` |
| Password | `123` |

## Running the application

```
mvn spring-boot:run
```

Then open <http://localhost:8080>.

To build an executable jar instead:

```
mvn clean package
java -jar target/wiki-admin-login-1.0.0.jar
```

## Structure

```
src/main/java/com/bit235/wiki
├── WikiLoginApplication.java      entry point
├── controller
│   └── LoginController.java       GET / and /login, POST /login, GET /welcome, GET /logout
├── service
│   └── AuthenticationService.java hard-coded account and validation rules
└── model
    ├── LoginCredentials.java      form-backing object
    └── AuthResult.java            success or failure outcome

src/main/resources
├── templates
│   ├── login.html                 login screen
│   ├── welcome.html               welcome message
│   └── login-error.html           error page
└── static/css/style.css           shared styling
```

## Request flow

1. `GET /` or `GET /login` → `LoginController.showLoginPage` → `login` view.
2. `POST /login` → `LoginController.processLogin` → `AuthenticationService.authenticate`.
3. On success the username is stored in the HTTP session and the response redirects to `/welcome`.
4. `GET /welcome` renders the welcome page, or redirects to `/login` when no session exists.
5. On failure the controller returns the `login-error` view with a message for the user.
