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
    private final Map<String, Scene> scenes = new HashMap<>();

    public Navigator(Stage stage) {
        this.stage = stage;
    }

    public void register(String page, Scene scene) {
        scenes.put(page, scene);
    }

    public void show(String page) {
        stage.setScene(scenes.get(page));
    }

    /**
     * Builds the dropdown that switches to the chosen page's scene.
     *
     * @return the navigation dropdown
     */
    public ComboBox<String> createDropDown() {
        ComboBox<String> dropDownMenu = new ComboBox<>();
        dropDownMenu.getItems().addAll(BROWSE, USER_INFO, PLAYLISTS, ADMIN, LOGOUT);
        dropDownMenu.setPromptText("Select an option");
        dropDownMenu.setOnAction(event -> {
            String selectedOption = dropDownMenu.getValue();
            if (selectedOption != null) {
                show(selectedOption);
            }
        });
        return dropDownMenu;
    }
}
