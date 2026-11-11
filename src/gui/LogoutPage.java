package gui;

import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class LogoutPage {

    /**
     * Builds the logout page. Opening the page clears the logged-in user.
     *
     * @param navigator used to build the navigation dropdown
     * @param session the login state to clear on logout
     * @return the logout page
     */
    public static VBox create(Navigator navigator, Session session) {
        /* Create the layout for the logout page */
        VBox logoutPage = PageLayout.page("lightyellow");

        /* Create the title label for the logout page */
        Label logoutLabel = PageLayout.heading("Logout", 16);
        logoutPage.getChildren().add(logoutLabel);

        /* Clear the logged-in user each time the logout page is opened */
        navigator.onShow(Navigator.LOGOUT, session::end);

        /* Create the logout message label */
        Label logoutMessageLabel = new Label("You have been logged out.");
        logoutPage.getChildren().add(logoutMessageLabel);

        /* Add the navigation label and dropdown menu */
        logoutPage.getChildren().addAll(PageLayout.navigation(navigator));

        return logoutPage;
    }
}
