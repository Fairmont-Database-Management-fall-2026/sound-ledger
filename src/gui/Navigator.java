package gui;

import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;

import java.util.HashMap;
import java.util.Map;

/**
 * Switches the stage between registered page scenes. Provides a dropdown for navigation.
 */
public class Navigator {
    /**
     * Navigation option for the browse page.
     */
    public static final String BROWSE = "Browse Collection";

    /**
     * Navigation option for the logout page.
     */
    public static final String LOGOUT = "Logout";


    /**
     * Navigation option for the login page, shown when nobody is logged in.
     */
    public static final String LOGIN = "Login";

    /**
     * Navigation target for the create user page.
     */
    public static final String CREATE_USER = "Create user";

    /**
     * Navigation option for the user info page.
     */
    public static final String USER_INFO = "User Info";

    /**
     * Navigation option for the playlists page.
     */
    public static final String PLAYLISTS = "Playlists";

    /**
     * Navigation option for the admin page.
     */
    public static final String ADMIN = "Admin";

    private final Stage stage;
    private final Session session;
    private final Map<String, Scene> scenes = new HashMap<>();
    private final Map<String, Runnable> onShowActions = new HashMap<>();

    public Navigator(Stage stage, Session session) {
        this.stage = stage;
        this.session = session;
    }

    public void register(String page, Scene scene) {
        scenes.put(page, scene);
    }

    /**
     * Sets an action that runs each time the page is shown, for example to reload its data.
     *
     * @param page the page to watch
     * @param action the action to run after the page is shown
     */
    public void onShow(String page, Runnable action) {
        onShowActions.put(page, action);
    }

    public void show(String page) {
        if (ADMIN.equals(page) && !session.isAdmin()) {
            return;
        }
        stage.setScene(scenes.get(page));
        Runnable action = onShowActions.get(page);
        if (action != null) {
            action.run();
        }
    }

    /**
     * Builds the dropdown that switches to the chosen page's scene.
     *
     * @return the navigation dropdown
     */
    public ComboBox<String> createDropDown() {
        ComboBox<String> dropDownMenu = new ComboBox<>();
        dropDownMenu.setPromptText("Select an option");
        refreshOptions(dropDownMenu);
        dropDownMenu.setOnShowing(event -> refreshOptions(dropDownMenu));
        // TODO: returning to Browse Songs a second time leaves this dropdown in a bad state; fix later.
        dropDownMenu.setOnAction(event -> {
            String selectedOption = dropDownMenu.getValue();
            if (selectedOption != null) {
                show(selectedOption);
            }
        });
        return dropDownMenu;
    }

    /**
     * Rebuilds the dropdown options so the last entry is Logout or Login, based on the session.
     *
     * @param dropDownMenu the dropdown to update
     */
    private void refreshOptions(ComboBox<String> dropDownMenu) {
        String authOption = session.isLoggedIn() ? LOGOUT : LOGIN;
        dropDownMenu.getItems().setAll(BROWSE, USER_INFO, PLAYLISTS);
        if (session.isAdmin()) {
            dropDownMenu.getItems().add(ADMIN);
        }
        dropDownMenu.getItems().add(authOption);
        if (!dropDownMenu.getItems().contains(dropDownMenu.getValue())) {
            dropDownMenu.setValue(null);
        }
    }
}
