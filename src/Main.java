import jdbc.DatabaseConnection;
import repo.PlaylistRepository;
import repo.SongRepository;
import repo.StreamRepository;
import repo.UserRepository;
import gui.AdminPage;
import gui.BrowsePage;
import gui.DatabaseChooser;
import gui.LoginPage;
import gui.LogoutPage;
import gui.Navigator;
import gui.PlaylistsPage;
import gui.UserInfoPage;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * JavaFX entry point. Connects to a database and shows the pages from the gui package.
 */
public class Main extends Application {

    /**
     * Launches the JavaFX application.
     *
     * @param args command-line arguments, passed through to {@code launch}
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Connects to a database, builds every page up front, and shows the login scene.
     *
     * @param primaryStage the window provided by the JavaFX runtime
     */
    @Override
    public void start(Stage primaryStage) {
        DatabaseConnection database = DatabaseChooser.choose();
        if (database == null) {
            Platform.exit();
            return;
        }
        SongRepository songRepository = new SongRepository(database);
        UserRepository userRepository = new UserRepository(database);
        StreamRepository streamRepository = new StreamRepository(database);
        PlaylistRepository playlistRepository = new PlaylistRepository(database);

        primaryStage.setTitle("Music Player Project");

        Navigator navigator = new Navigator(primaryStage);
        navigator.register(Navigator.BROWSE, new Scene(BrowsePage.create(songRepository, navigator), 650, 600));
        navigator.register(Navigator.USER_INFO, new Scene(UserInfoPage.create(navigator), 650, 600));
        navigator.register(Navigator.PLAYLISTS, new Scene(PlaylistsPage.create(playlistRepository, navigator), 650, 600));
        navigator.register(Navigator.ADMIN,
                new Scene(AdminPage.createAdminPage(navigator.createDropDown(), streamRepository), 650, 600));
        navigator.register(Navigator.LOGOUT, new Scene(LogoutPage.create(navigator), 650, 600));

        primaryStage.setScene(new Scene(LoginPage.create(userRepository, navigator), 350, 300));
        primaryStage.show();
    }

}


