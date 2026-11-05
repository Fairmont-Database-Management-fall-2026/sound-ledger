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
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.ObservableList;
import javafx.collections.FXCollections;
import javafx.collections.transformation.FilteredList;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class Main extends Application {

    private static Stage primaryStage;
    private static Scene scene;
    private static Scene browseScene;
    private static Scene userInfoScene;
    private static Scene playlistsScene;
    private static Scene adminScene;
    private static Scene logoutScene;

    // gets filled in from the database once the browse page loads
    private static ObservableList<Song> songsList = FXCollections.observableArrayList();

    private static ObservableList<Playlist> playlists = FXCollections.observableArrayList(
        new Playlist("Playlist 1", 1, 1, "2024-06-06", new ArrayList<>(songsList)) // Sample data, fill with database
    );

    private static ObservableList<Stream> streams = FXCollections.observableArrayList(
        new Stream(songsList.get(0), "2024-06-06 12:00:00"), // Sample data, fill with database
        new Stream(songsList.get(1), "2024-06-06 12:05:00"),
        new Stream(songsList.get(2), "2024-06-06 12:10:00")
    );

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
        browseScene = new Scene(browseCollection, 650, 600);
        userInfoScene = new Scene(userInfo, 650, 600);
        playlistsScene = new Scene(playlists, 650, 600);
        adminScene = new Scene(adminPage, 650, 600);
        logoutScene = new Scene(logoutPage, 650, 600);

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
            return;
        }

        String role;
        try {
            role = UserRepository.authenticate(username, password);
        } catch (Exception e) {
            messageLabel.setText("Couldn't reach the database: " + e.getMessage());
            return;
        }

        if (role == null) {
            messageLabel.setText("Incorrect username or password.");
        } else if (role.equals("admin")) {
            primaryStage.setScene(adminScene);
        } else {
            primaryStage.setScene(browseScene);
        }
    }

    private VBox createBrowsePage() {
        //Create the page for the first set of queries
        VBox browsePage = new VBox(10);
        browsePage.setStyle("-fx-background-color: lightgreen;");
        browsePage.setAlignment(Pos.CENTER);
        browsePage.setPadding(new Insets(20));

        Label browseLabel = new Label("Browse Collection");
        browseLabel.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 16));

        Label searchLabel = new Label("Search");
        searchLabel.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 12));
        TextField searchField = new TextField();
        searchField.setPromptText("Enter your search term");
        ComboBox<String> searchCategoryComboBox = new ComboBox<>();
        searchCategoryComboBox.getItems().addAll("Title", "Artist", "Genre", "Release Date");
        searchCategoryComboBox.setPromptText("Select category");
        searchCategoryComboBox.setValue("Title");

        Label dbMessageLabel = new Label();

        Button searchButton = new Button("Search");
        searchButton.setOnAction(event -> {
            String term = searchField.getText();
            String category = searchCategoryComboBox.getValue();
            try {
                songsList.setAll(SongRepository.search(term, category));
                dbMessageLabel.setText("");
            } catch (Exception e) {
                dbMessageLabel.setText("Search failed: " + e.getMessage());
            }
        });

        TableView<Song> table = new TableView();
        TableColumn<Song, String> songTitleColumn = new TableColumn("Song Title");
        TableColumn<Song, String> artistColumn = new TableColumn("Artist");
        TableColumn<Song, String> genreColumn = new TableColumn("Genre");
        TableColumn<Song, String> releaseDateColumn = new TableColumn("Release Date");
        TableColumn<Song, String> hyperLinkColumn = new TableColumn("Hyperlink");

        songTitleColumn.setMinWidth(150);
        artistColumn.setMinWidth(150);
        genreColumn.setMinWidth(100);
        releaseDateColumn.setMinWidth(100);
        hyperLinkColumn.setMinWidth(200);

        songTitleColumn.setCellValueFactory(
            new PropertyValueFactory<Song, String>("title")
        );
        artistColumn.setCellValueFactory(
            new PropertyValueFactory<Song, String>("artist")
        );
        genreColumn.setCellValueFactory(
            new PropertyValueFactory<Song, String>("genre")
        );
        releaseDateColumn.setCellValueFactory(
            new PropertyValueFactory<Song, String>("releaseDate")
        );
        hyperLinkColumn.setCellValueFactory(
            new PropertyValueFactory<Song, String>("hyperLink")
        );

        
        table.setItems(songsList);
        table.getColumns().addAll(
            songTitleColumn, 
            artistColumn, 
            genreColumn, 
            releaseDateColumn, 
            hyperLinkColumn);

        // pull the full song list from the DB the first time this page is built
        try {
            songsList.setAll(SongRepository.getAllSongs());
        } catch (Exception e) {
            dbMessageLabel.setText("Couldn't load songs: " + e.getMessage());
        }

        Label navigationLabel = new Label("Navigate to:"); // Create a dropdown menu for navigation options
        ComboBox<String> dropDownMenu = createNavigationDropDown();
        
        browsePage.getChildren().addAll(
            browseLabel, 
            searchLabel, 
            searchField, 
            searchCategoryComboBox, 
            searchButton, 
            dbMessageLabel, 
            table, 
            navigationLabel, 
            dropDownMenu);


        return browsePage;
    }

    private VBox createUserInfoPage() {
        //Create the page for the second and fourth queries
        VBox userInfoPage = new VBox(10);
        userInfoPage.setStyle("-fx-background-color: lightcoral;");
        userInfoPage.setAlignment(Pos.CENTER);
        userInfoPage.setPadding(new Insets(20));

        Label userInfoLabel = new Label("Streaming History");
        userInfoLabel.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 16));
        userInfoPage.getChildren().add(userInfoLabel);

        // Implement logic for displaying user information here
        TableView<Stream> streamTable = new TableView<>();
        TableColumn<Stream, String> songNameColumn = new TableColumn<>("Song Name");
        TableColumn<Stream, String> timestampColumn = new TableColumn<>("Timestamp");

        songNameColumn.setCellValueFactory(
            new PropertyValueFactory<Stream, String>("songName")
        );
        timestampColumn.setCellValueFactory(
            new PropertyValueFactory<Stream, String>("timestamp")
        );

        streamTable.getColumns().addAll(songNameColumn, timestampColumn);
        streamTable.setItems(streams); // Assuming you have a list of streams for the current user
        userInfoPage.getChildren().add(streamTable);

        Label favoriteArtistLabel = new Label("Favorite Artists");
        favoriteArtistLabel.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 16));
        userInfoPage.getChildren().add(favoriteArtistLabel);

        Map<String, Integer> artistCount = new HashMap<>();

        for (int i = 0; i < streams.size(); i++) {
            Stream stream = streams.get(i);
            Song song = stream.getSong();
            String artist = song.getArtist();
            artistCount.put(artist, artistCount.getOrDefault(artist, 0) + 1);

        }
        for (Map.Entry<String, Integer> entry : artistCount.entrySet()) {
            Label artistLabel = new Label(entry.getKey() + " (" + entry.getValue() + ")");
            userInfoPage.getChildren().add(artistLabel);
        }
        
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

        Label playlistsLabel = new Label("My Playlists");
        playlistsLabel.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 16));
        playlistsPage.getChildren().add(playlistsLabel);

        for (Playlist playlist : playlists) { // Still need to add check for if user ID equals the current user's ID
            Label playlistLabel = new Label(playlist.getName() + " (ID: " + playlist.getId() + ", Date Created: " + playlist.getDateCreated() + ")");
            playlistsPage.getChildren().add(playlistLabel);

            TableView<Song> songTable = new TableView<>();
            TableColumn<Song, String> titleColumn = new TableColumn<>("Title");
            TableColumn<Song, String> artistColumn = new TableColumn<>("Artist");
            TableColumn<Song, String> genreColumn = new TableColumn<>("Genre");
            TableColumn<Song, String> releaseDateColumn = new TableColumn<>("Release Date");
            TableColumn<Song, String> hyperLinkColumn = new TableColumn<>("HyperLink");

            titleColumn.setCellValueFactory(
                new PropertyValueFactory<>("title")
            );
            artistColumn.setCellValueFactory(
                new PropertyValueFactory<>("artist")
            );
            genreColumn.setCellValueFactory(
                new PropertyValueFactory<>("genre")
            );
            releaseDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("releaseDate")
            );
            hyperLinkColumn.setCellValueFactory(
                new PropertyValueFactory<>("hyperLink")
            );

            songTable.getColumns().addAll(titleColumn, artistColumn, genreColumn, releaseDateColumn, hyperLinkColumn);
            songTable.setItems(FXCollections.observableArrayList(playlist.getSongs()));
            playlistsPage.getChildren().add(songTable);
        }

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
        adminLabel.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 16));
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
        logoutLabel.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 16));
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


