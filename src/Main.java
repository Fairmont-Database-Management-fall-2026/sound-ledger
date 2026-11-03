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
import javafx.scene.control.ComboBox;

public class Main extends Application {

    private static Stage primaryStage;
    private static Scene scene;
    private static Scene browseScene;
    private static Scene userInfoScene;
    private static Scene playlistsScene;
    private static Scene adminScene;
    private static Scene logoutScene;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        Main.primaryStage = primaryStage;

        primaryStage.setTitle("Music Player Project");

        VBox loginPage = createLoginPage(); //Create the login page itself
        VBox browseCollection = createBrowsePage(); // creates page for first query
        VBox userInfo = createUserInfoPage(); // creates page for second and fourth queries
        VBox playlists = createPlaylistsPage(); // creates page for third query
        VBox adminPage = createAdminPage(); // creates page for admin queries
        VBox logoutPage = createLogoutPage(); // creates page for logout

        //Displays the login page
        scene = new Scene(loginPage, 350, 300);
        browseScene = new Scene(browseCollection, 350, 300);
        userInfoScene = new Scene(userInfo, 350, 300);
        playlistsScene = new Scene(playlists, 350, 300);
        adminScene = new Scene(adminPage, 350, 300);
        logoutScene = new Scene(logoutPage, 350, 300);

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

            primaryStage.setScene(browseScene);

            //Credential verification will go here
            //Check username and password against the database
            //Determine whether the user is a member or administrator
        }
    }

    private VBox createBrowsePage() {
        //Create the page for the first set of queries
        VBox browsePage = new VBox(10);
        browsePage.setStyle("-fx-background-color: lightgreen;");
        browsePage.setAlignment(Pos.CENTER);
        browsePage.setPadding(new Insets(20));

        Label browseLabel = new Label("Browse Collection");
        browsePage.getChildren().add(browseLabel);

        // Implement logic for browsing the collection here

        Label navigationLabel = new Label("Navigate to:"); // Create a dropdown menu for navigation options
        ComboBox<String> dropDownMenu = createNavigationDropDown();
        browsePage.getChildren().addAll(navigationLabel, dropDownMenu);


        return browsePage;
    }

    private VBox createUserInfoPage() {
        //Create the page for the second and fourth queries
        VBox userInfoPage = new VBox(10);
        userInfoPage.setStyle("-fx-background-color: lightcoral;");
        userInfoPage.setAlignment(Pos.CENTER);
        userInfoPage.setPadding(new Insets(20));

        Label userInfoLabel = new Label("User Information");
        userInfoPage.getChildren().add(userInfoLabel);

        // Implement logic for displaying user information here
        
        Label navigationLabel = new Label("Navigate to:"); // Create a dropdown menu for navigation options
        ComboBox<String> dropDownMenu = createNavigationDropDown();
        userInfoPage.getChildren().addAll(navigationLabel, dropDownMenu);

        return userInfoPage;
    }

    private VBox createPlaylistsPage() {
        //Create the page for the third query
        VBox playlistsPage = new VBox(10);
        playlistsPage.setStyle("-fx-background-color: lightblue;");
        playlistsPage.setAlignment(Pos.CENTER);
        playlistsPage.setPadding(new Insets(20));

        Label playlistsLabel = new Label("Playlists");
        playlistsPage.getChildren().add(playlistsLabel);

        // Implement logic for displaying playlists here

        Label navigationLabel = new Label("Navigate to:"); // Create a dropdown menu for navigation options
        ComboBox<String> dropDownMenu = createNavigationDropDown();
        playlistsPage.getChildren().addAll(navigationLabel, dropDownMenu);

        return playlistsPage;
    }

    private VBox createAdminPage() {
        //Create the page for the admin queries
        VBox adminPage = new VBox(10);
        adminPage.setStyle("-fx-background-color: lightpink;");
        adminPage.setAlignment(Pos.CENTER);
        adminPage.setPadding(new Insets(20));

        Label adminLabel = new Label("Admin Panel");
        adminPage.getChildren().add(adminLabel);

        // Implement logic for the admin panel here

        Label navigationLabel = new Label("Navigate to:"); // Create a dropdown menu for navigation options
        ComboBox<String> dropDownMenu = createNavigationDropDown();
        adminPage.getChildren().addAll(navigationLabel, dropDownMenu);

        return adminPage;
    }

    private VBox createLogoutPage() {
        //Create the page for logging out
        VBox logoutPage = new VBox(10);
        logoutPage.setStyle("-fx-background-color: lightyellow;");
        logoutPage.setAlignment(Pos.CENTER);
        logoutPage.setPadding(new Insets(20));

        Label logoutLabel = new Label("Logout");
        logoutPage.getChildren().add(logoutLabel);

        // Implement logic for logging out here

        Label navigationLabel = new Label("Navigate to:"); // Create a dropdown menu for navigation options
        ComboBox<String> dropDownMenu = createNavigationDropDown();
        logoutPage.getChildren().addAll(navigationLabel, dropDownMenu);

        return logoutPage;
    }

    private ComboBox<String> createNavigationDropDown() {
        ComboBox<String> dropDownMenu = new ComboBox<>();
        dropDownMenu.getItems().addAll("Browse Collection", "User Info", "Playlists", "Admin", "Logout");
        dropDownMenu.setPromptText("Select an option");
        dropDownMenu.setOnAction(event -> {
            String selectedOption = dropDownMenu.getValue();
            switch (selectedOption) {
                case "Browse Collection":
                    primaryStage.setScene(browseScene);
                    break;
                case "User Info":
                    primaryStage.setScene(userInfoScene);
                    break;
                case "Playlists":
                    primaryStage.setScene(playlistsScene);
                    break;
                case "Admin":
                    primaryStage.setScene(adminScene);
                    break;
                case "Logout":
                    primaryStage.setScene(logoutScene);
                    break;
            }
        });
        return dropDownMenu;
    }

}


