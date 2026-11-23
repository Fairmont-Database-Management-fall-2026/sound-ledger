package gui;

import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

/**
 * Collapsible side menu shown beside every page that needs navigation.
 */
public final class Sidebar {

    private Sidebar() {
    }

    /**
     * Places a page beside the side menu. The menu's toggle button shows and hides the options.
     *
     * @param content the page to show next to the menu
     * @param navigator used to switch pages
     * @param session used to show the Admin option and the Login or Logout option
     * @return the page with its side menu
     */
    public static BorderPane wrap(Parent content, Navigator navigator, Session session) {
        Button browse = menuButton("Browse Collection (Home)", () -> navigator.show(Navigator.BROWSE));
        Button playlists = menuButton("My Playlists", () -> navigator.show(Navigator.PLAYLISTS));
        Button userInfo = menuButton("User Info", () -> navigator.show(Navigator.USER_INFO));
        Button admin = menuButton("Admin", () -> navigator.show(Navigator.ADMIN));
        Button auth = menuButton("", () -> navigator.show(session.isLoggedIn() ? Navigator.LOGOUT : Navigator.LOGIN));

        Runnable refresh = () -> {
            boolean isAdmin = session.isAdmin();
            admin.setVisible(isAdmin);
            admin.setManaged(isAdmin);
            auth.setText(session.isLoggedIn() ? Navigator.LOGOUT : Navigator.LOGIN);
        };
        refresh.run();
        navigator.onAnyShow(refresh);

        VBox menu = new VBox(8, browse, playlists, userInfo, admin, auth);
        menu.setPrefWidth(170);

        Button toggle = new Button("\u2630 Menu");
        toggle.setMaxWidth(Double.MAX_VALUE);
        toggle.setOnAction(event -> {
            boolean open = !menu.isVisible();
            menu.setVisible(open);
            menu.setManaged(open);
        });

        VBox sidebar = new VBox(10, toggle, menu);
        sidebar.setPadding(new Insets(10));
        sidebar.setStyle("-fx-background-color: #dddddd;");

        BorderPane layout = new BorderPane(content);
        layout.setLeft(sidebar);
        return layout;
    }

    /**
     * Creates a full-width menu button.
     *
     * @param text the button label
     * @param action the action to run when clicked
     * @return the button
     */
    private static Button menuButton(String text, Runnable action) {
        Button button = new Button(text);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setOnAction(event -> action.run());
        return button;
    }
}
