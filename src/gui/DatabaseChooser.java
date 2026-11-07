package gui;

import jdbc.DatabaseConnection;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;

import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseChooser {

    /**
     * Asks which database to use and repeats until one can be reached or the user quits.
     *
     * @return the connected database, or {@code null} if the user quits
     */
    public static DatabaseConnection choose() {
        ButtonType awsButton = new ButtonType("Landen's AWS");
        ButtonType localButton = new ButtonType("Local instance");
        ButtonType quitButton = new ButtonType("Quit", ButtonBar.ButtonData.CANCEL_CLOSE);

        while (true) {
            Alert choice = new Alert(Alert.AlertType.NONE,
                    "Which database should the app use?", awsButton, localButton, quitButton);
            choice.setTitle("Database");
            choice.setHeaderText("Select a database");
            choice.setResizable(true);
            choice.getDialogPane().setMinWidth(480);
            ButtonType selected = choice.showAndWait().orElse(quitButton);

            if (selected == quitButton) {
                return null;
            }

            DatabaseConnection.Target target = selected == localButton
                    ? DatabaseConnection.Target.LOCAL
                    : DatabaseConnection.Target.AWS;
            DatabaseConnection candidate = new DatabaseConnection(target);

            try (Connection ignored = candidate.getConnection()) {
                return candidate;
            } catch (SQLException | IllegalStateException e) {
                Alert error = new Alert(Alert.AlertType.ERROR, e.getMessage());
                error.setTitle("Connection failed");
                error.setHeaderText("Could not connect to "
                        + (target == DatabaseConnection.Target.LOCAL ? "the local instance" : "Landen's AWS"));
                error.showAndWait();
            }
        }
    }
}
