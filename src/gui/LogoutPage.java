package gui;


import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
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
        Label logoutMessageLabel = new Label("Click the button below to log out.");



        Button logoutButton = new Button("Log out");
        logoutButton.setOnAction(event -> {
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                    "Are you sure you want to log out?",
                    ButtonType.YES, ButtonType.NO);
            confirm.setTitle("Log out");
            confirm.setHeaderText(null);
            confirm.initOwner(logoutButton.getScene().getWindow());

            confirm.showAndWait()
                    .filter(ButtonType.YES::equals)
                    .ifPresent(choice -> {
                        session.end();                     // clear the logged-in user
                        navigator.show(Navigator.LOGIN);   // go back to the login page
                    });
        });

        logoutPage.getChildren().addAll(logoutLabel, logoutMessageLabel, logoutButton);

        /* Add the navigation label and dropdown menu */
        logoutPage.getChildren().addAll(PageLayout.navigation(navigator));

        return logoutPage;
    }
}
