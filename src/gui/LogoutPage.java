package gui;

import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class LogoutPage {

    /**
     * Builds the logout page. Logout logic is not implemented yet.
     *
     * @param navigator used to build the navigation dropdown
     * @return the logout page
     */
    public static VBox create(Navigator navigator) {
        /* Create the layout for the logout page */
        VBox logoutPage = PageLayout.page("lightyellow");

        /* Create the title label for the logout page */
        Label logoutLabel = PageLayout.heading("Logout", 16);
        logoutPage.getChildren().add(logoutLabel);

        /* TODO: Implement logic for logging out here */

        /* Create the logout message label */
        Label logoutMessageLabel = new Label("You have been logged out.");
        logoutPage.getChildren().add(logoutMessageLabel);

        /* Add the navigation label and dropdown menu */
        logoutPage.getChildren().addAll(PageLayout.navigation(navigator));

        return logoutPage;
    }
}
