package gui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import obj.Song;
import obj.Stream;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserInfoPage {

    /**
     * Builds the streaming history, favorite artists, and navigation.
     *
     * @param navigator used to build the navigation dropdown
     * @return the user info page
     */
    public static VBox create(Navigator navigator) {
        VBox userInfoPage = new VBox(10);
        userInfoPage.setStyle("-fx-background-color: lightcoral;");
        userInfoPage.setAlignment(Pos.CENTER);
        userInfoPage.setPadding(new Insets(20));

        Label userInfoLabel = new Label("Streaming History");
        userInfoLabel.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 16));
        userInfoPage.getChildren().add(userInfoLabel);

        // stream history is not loaded from the database yet
        ObservableList<Stream> streams = FXCollections.observableArrayList();

        TableView<Stream> streamTable = new TableView<>();
        TableColumn<Stream, String> songNameColumn = new TableColumn<>("Song Name");
        TableColumn<Stream, String> timestampColumn = new TableColumn<>("Timestamp");

        songNameColumn.setCellValueFactory(new PropertyValueFactory<Stream, String>("songName"));
        timestampColumn.setCellValueFactory(new PropertyValueFactory<Stream, String>("timestamp"));

        streamTable.getColumns().addAll(List.of(songNameColumn, timestampColumn));
        streamTable.setItems(streams);
        userInfoPage.getChildren().add(streamTable);

        Label favoriteArtistLabel = new Label("Favorite Artists");
        favoriteArtistLabel.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 16));
        userInfoPage.getChildren().add(favoriteArtistLabel);

        Map<String, Integer> artistCount = new HashMap<>();
        for (Stream stream : streams) {
            Song song = stream.getSong();
            String artist = song.getArtist();
            artistCount.put(artist, artistCount.getOrDefault(artist, 0) + 1);
        }
        for (Map.Entry<String, Integer> entry : artistCount.entrySet()) {
            Label artistLabel = new Label(entry.getKey() + " (" + entry.getValue() + ")");
            userInfoPage.getChildren().add(artistLabel);
        }

        Label navigationLabel = new Label("Navigate to:");
        ComboBox<String> dropDownMenu = navigator.createDropDown();
        userInfoPage.getChildren().addAll(navigationLabel, dropDownMenu);

        return userInfoPage;
    }
}
