import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;



public class LogoutPage {


    public static VBox createLogoutPage(ComboBox<String> navDropDown, Runnable onLogout) {
        VBox logoutPage = new VBox(10);
        logoutPage.setStyle("-fx-background-color: lightyellow;");
        logoutPage.setAlignment(Pos.CENTER);
        logoutPage.setPadding(new Insets(20));

        Label logoutLabel = new Label("Logout");
        logoutLabel.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 16));

        Label confirmLabel = new Label("Are you sure you want to log out?");

        Button logoutButton = new Button("Log Out");
        logoutButton.setOnAction(event -> onLogout.run());

        logoutPage.getChildren().addAll(
                logoutLabel,
                confirmLabel,
                logoutButton,
                new Label("Navigate to:"),
                navDropDown);
        return logoutPage;
    }
}