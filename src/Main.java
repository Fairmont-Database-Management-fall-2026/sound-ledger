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
import javafx.scene.Parent;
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
        registerPages(navigator, songRepository, streamRepository, playlistRepository);

        primaryStage.setScene(new Scene(LoginPage.create(userRepository, navigator), 350, 300));
        primaryStage.show();
    }

    /**
     * Builds every page and registers it with the navigator.
     *
     * @param navigator the navigator that switches between pages
     * @param songRepository used by the browse page
     * @param streamRepository used by the admin page
     * @param playlistRepository used by the playlists page
     */
    private static void registerPages(Navigator navigator, SongRepository songRepository,
                                      StreamRepository streamRepository, PlaylistRepository playlistRepository) {
        navigator.register(Navigator.BROWSE, pageScene(BrowsePage.create(songRepository, navigator)));
        navigator.register(Navigator.USER_INFO, pageScene(UserInfoPage.create(navigator)));
        navigator.register(Navigator.PLAYLISTS, pageScene(PlaylistsPage.create(playlistRepository, navigator)));
        navigator.register(Navigator.ADMIN,
                pageScene(AdminPage.createAdminPage(navigator.createDropDown(), streamRepository)));
        navigator.register(Navigator.LOGOUT, pageScene(LogoutPage.create(navigator)));
    }

    /**
     * Wraps a page in a scene at the standard page size.
     *
     * @param root the page to show
     * @return a scene that holds the page
     */
    private static Scene pageScene(Parent root) {
        return new Scene(root, 650, 600);
    }

}


