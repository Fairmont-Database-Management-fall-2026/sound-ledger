package gui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;

public class LogoutPage {

    /**
     * Builds the logout page. Logout logic is not implemented yet.
     *
     * @param navigator used to build the navigation dropdown
     * @return the logout page
     */
    public static VBox create(Navigator navigator) {
        VBox logoutPage = new VBox(10);
        logoutPage.setStyle("-fx-background-color: lightyellow;");
        logoutPage.setAlignment(Pos.CENTER);
        logoutPage.setPadding(new Insets(20));

        Label logoutLabel = new Label("Logout");
        logoutLabel.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 16));
        logoutPage.getChildren().add(logoutLabel);

        // Implement logic for logging out here

        Label navigationLabel = new Label("Navigate to:");
        ComboBox<String> dropDownMenu = navigator.createDropDown();
        logoutPage.getChildren().addAll(navigationLabel, dropDownMenu);

        return logoutPage;
    }
}
