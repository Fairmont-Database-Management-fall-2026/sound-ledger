import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class Main extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

        primaryStage.setTitle("Music Player Project");

        //Create the login page itself
        VBox loginPage = createLoginPage();

        //Displays the login page
        Scene scene = new Scene(loginPage, 350, 300);

        primaryStage.setScene(scene);
        primaryStage.show();
    }

    //Creates the login page
    private VBox createLoginPage() {

        //Create labels and text fields for user credentials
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

        //Create login button
        Button loginButton = createLoginButton(
                usernameField,
                passwordField,
                messageLabel
        );

        //Add everything to the login page
        //Vbox makes a vertical column for its children.
        VBox loginPage = new VBox(10);

        loginPage.setStyle("-fx-background-color: blue;");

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

    //Creates the login button and handles its event
    private Button createLoginButton(
            TextField usernameField,
            PasswordField passwordField,
            Label messageLabel) {

        Button loginButton = new Button("Login");

        loginButton.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent event) {

                String username = usernameField.getText();
                String password = passwordField.getText();

                handleLogin(username, password, messageLabel);
            }
        });

        return loginButton;
    }

    //Handles login input and credential verification
    private void handleLogin(
            String username,
            String password,
            Label messageLabel) {

        if (username.isEmpty() || password.isEmpty()) {

            messageLabel.setText("Please enter both fields.");

        } else {

            messageLabel.setText("User has logged in");

            //Credential verification will go here
            //Check username and password against the database
            //Determine whether the user is a member or administrator
        }
    }
}


