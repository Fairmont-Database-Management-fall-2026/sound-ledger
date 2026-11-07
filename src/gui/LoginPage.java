package gui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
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
        Label title = new Label("Music Player Project: name TBD");
        title.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 18));

        Label usernameLabel = new Label("Username");
        usernameLabel.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 12));
        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter your username");

        Label passwordLabel = new Label("Password");
        passwordLabel.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 12));
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter your password");

        Label messageLabel = new Label();

        Button loginButton = new Button("Login");
        loginButton.setOnAction(event ->
                handleLogin(usernameField.getText(), passwordField.getText(),
                        messageLabel, userRepository, navigator));

        VBox loginPage = new VBox(10);
        loginPage.setStyle("-fx-background-color: lightblue;");
        loginPage.setAlignment(Pos.CENTER);
        loginPage.setPadding(new Insets(20));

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

    private static void handleLogin(String username, String password, Label messageLabel,
                                    UserRepository userRepository, Navigator navigator) {
        if (username.isEmpty() || password.isEmpty()) {
            messageLabel.setText("Please enter both fields.");
            return;
        }

        String role;
        try {
            role = userRepository.authenticate(username, password);
        } catch (Exception e) {
            messageLabel.setText("Couldn't reach the database: " + e.getMessage());
            return;
        }

        if (role == null) {
            messageLabel.setText("Incorrect username or password.");
        } else if (role.equals("admin")) {
            navigator.show(Navigator.ADMIN);
        } else {
            navigator.show(Navigator.BROWSE);
        }
    }
}
