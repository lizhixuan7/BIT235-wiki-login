<!-- Zhixuan Li | S1580666 |  -->
# BIT235 Part A learning example

This Spring Boot example supports development practice for the Wiki administrator login task. The assessment guide requires you to write your own submitted code. Build your implementation after working through the example. Capture screenshots from your implementation and explain the request flow during the demonstration.

## Run the example

Use JDK 17 or later and Maven 3.6.3 or later. From the directory containing `pom.xml`, run `mvn spring-boot:run`. Open `http://127.0.0.1:8080/`. The one local demo account is `zhixuan` with password `123`. Its fixed credentials are for this classroom exercise.

## Trace the request

- `GET /` asks the controller for the Thymeleaf sign-in view.
- The form posts `username` and `password` to `POST /login`.
- The controller passes the form fields to `AuthService`. The service gets the one account from `AdminRepository` and compares both fields.
- A match stores the username in the HTTP session and redirects to `GET /welcome`. The controller passes the session value to the welcome view through the Spring model.
- A mismatch adds a generic message to the model and displays the error view. The retry link opens the sign-in screen again.
- The sign-out button posts to `/logout`, destroys the session and redirects to the sign-in form.

## Checks to run on your implementation

| Test | Expected result |
| --- | --- |
| Open the sign-in screen | Username and password fields appear |
| Submit the exact credentials | Administrator welcome page shows the username |
| Submit a wrong password or wrong username | Error page displays a message and a retry link |
| Follow the retry link | Sign-in screen appears again |
| Open the welcome address before signing in or after signing out | Browser returns to the sign-in screen |

To practise for the demo, explain where each form field goes, which class compares the two values, and how the view gets the username. Then change the credential comparison in your own code and predict how a test outcome will change before you run it.

Course sources used for the requirements are Melbourne Polytechnic's *BIT235 Assessment 2 Part A - Admin Login* (2026 Sem 5, pp. 1–4) and *Guide - Assessment 2 Part A - Wiki Administrator Login and User Authentication* (pp. 1–8).
