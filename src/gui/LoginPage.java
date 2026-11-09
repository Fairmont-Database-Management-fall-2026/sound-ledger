package gui;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import repo.UserRepository;

public class LoginPage {

    /**
     * Builds the login page.
     *
     * @param userRepository used to check credentials
     * @param navigator used to move to the admin or browse page after login
     * @return the login page
     */
    public static VBox create(UserRepository userRepository, Navigator navigator) {
        /* Create the title label for the login page */
        Label title = PageLayout.heading("Music Player Project: name TBD", 18);

        /* Create the username label and input field */
        Label usernameLabel = PageLayout.heading("Username", 12);
        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter your username");

        /* Create the password label and input field */
        Label passwordLabel = PageLayout.heading("Password", 12);
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter your password");

        /* Create the message label for displaying login feedback */
        Label messageLabel = new Label();

        /* Create the login button and its action handler */
        Button loginButton = new Button("Login");
        loginButton.setOnAction(event ->
                handleLogin(usernameField.getText(), passwordField.getText(),
                        messageLabel, userRepository, navigator));

        /* Create the layout for the login page */
        VBox loginPage = PageLayout.page("lightblue");

        /* Add all components to the layout */
        loginPage.getChildren().addAll(
                title,
                usernameLabel,
                usernameField,
                passwordLabel,
                passwordField,
                loginButton,
                messageLabel
        );

        return loginPage;
    }

    /**
     * Handles the login process by validating the input fields, authenticating the user,
     * and navigating to the appropriate page based on the user's role.
     *
     * @param username the entered username
     * @param password the entered password
     * @param messageLabel the label for displaying feedback messages
     * @param userRepository the repository used for user authentication
     * @param navigator used to navigate to different pages after login
     */
    private static void handleLogin(String username, String password, Label messageLabel,
                                    UserRepository userRepository, Navigator navigator) {
        /* Validate that both username and password fields are filled */
        if (username.isEmpty() || password.isEmpty()) {
            messageLabel.setText("Please enter both fields.");
            return;
        }

        String role;
        /* Authenticate the user and retrieve their role */
        try {
            role = userRepository.authenticate(username, password);
        } catch (Exception e) {
            messageLabel.setText("Couldn't reach the database: " + e.getMessage());
            return;
        }

        /* Check the authentication result and navigate accordingly */
        if (role == null) {
            messageLabel.setText("Incorrect username or password.");
        } else {
            navigateByRole(role, navigator);
        }
    }

    /**
     * Opens the admin page for admins and the browse page for everyone else.
     *
     * @param role the role returned by authentication
     * @param navigator used to move to the chosen page
     */
    private static void navigateByRole(String role, Navigator navigator) {
        if (role.equals("admin")) {
            navigator.show(Navigator.ADMIN);
        } else {
            navigator.show(Navigator.BROWSE);
        }
    }
}
