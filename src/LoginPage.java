import java.util.function.Consumer;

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

public class LoginPage {

    // creates the login page
    // this has been more of an annoying task than I thought it would be.
    //TODO move this to seperate files, I want to... punch an iron golem in minecraft and suffer the consequences.

    public static VBox createLoginPage(Consumer<String> onLoginSuccess) {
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

        Label loginMessageLabel = new Label();

        Button loginButton = createLoginButton(usernameField, passwordField, loginMessageLabel, onLoginSuccess);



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
                loginMessageLabel
        );

        return loginPage;
    }

    // Creates the login button and handles its event
    private static Button createLoginButton(TextField username, PasswordField password,
                                            Label messageLabel, Consumer<String> onLoginSuccess) {
        Button loginButton = new Button("Login");
        loginButton.setOnAction(event -> {
            String role = handleLogin(username.getText(), password.getText(), messageLabel);
            if (role != null) {
                // Clear the form so it's empty when the user comes back after logging out
                messageLabel.setText("You have been logged out");
                username.clear();
                password.clear();
                username.requestFocus();
                onLoginSuccess.accept(role);
            }
        });
        return loginButton;
    }

    // checks the credentials; returns the role on success or nothing on failure
    private static String handleLogin(String username, String password, Label messageLabel) {
        if (username.isEmpty() || password.isEmpty()) {
            messageLabel.setText("Please enter both fields.");
            return null;
        }

        String role;
        try {
            role = UserRepository.authenticate(username, password);
        } catch (Exception e) {
            messageLabel.setText("Couldn't reach the database: " + e.getMessage());
            return null;
        }

        if (role == null) {
            messageLabel.setText("Incorrect username or password.");
        }
        return role;
    }
}