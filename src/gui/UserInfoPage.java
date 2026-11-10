package gui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import obj.RankRow;
import obj.Stream;
import repo.StreamRepository;
import repo.UserRepository;

import java.util.ArrayList;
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
        VBox userInfoPage = PageLayout.page("lightcoral");

        /* Add the streaming history label */
        Label userInfoLabel = PageLayout.heading("Streaming History", 16);
        userInfoPage.getChildren().add(userInfoLabel);

        /* Initialize the stream history list and build its table */
        ObservableList<Stream> streams = FXCollections.observableArrayList();
        userInfoPage.getChildren().add(buildStreamTable(streams));

        /* Add the favorite artists label */
        Label favoriteArtistLabel = PageLayout.heading("Favorite Artists", 16);
        userInfoPage.getChildren().add(favoriteArtistLabel);

        /* Display the favorite artists and their stream counts */
        userInfoPage.getChildren().addAll(artistLabels(streams));

        /* Add the navigation label and drop-down menu */
        userInfoPage.getChildren().addAll(PageLayout.navigation(navigator));




        return userInfoPage;
    }

    /**
     * Builds the table that lists the streaming history.
     *
     * @param streams the streams to show
     * @return the stream table
     */
    private static TableView<Stream> buildStreamTable(ObservableList<Stream> streams) {
        TableView<Stream> streamTable = new TableView<>();
        streamTable.getColumns().addAll(List.of(
                streamColumn("Song Name", "songName"),
                streamColumn("Timestamp", "timestamp")));
        streamTable.setItems(streams);
        return streamTable;
    }

    /**
     * Creates a table column that shows one property of a stream.
     *
     * @param header the column heading
     * @param property the {@link Stream} property name to display
     * @return the configured column
     */
    private static TableColumn<Stream, String> streamColumn(String header, String property) {
        TableColumn<Stream, String> column = new TableColumn<>(header);
        column.setCellValueFactory(new PropertyValueFactory<Stream, String>(property));
        return column;
    }

    /**
     * Builds one label per artist showing how many streams that artist has.
     *
     * @param streams the streams to count
     * @return the artist labels
     */
    private static List<Label> artistLabels(List<Stream> streams) {
        List<Label> labels = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : countStreamsByArtist(streams).entrySet()) {
            labels.add(new Label(entry.getKey() + " (" + entry.getValue() + ")"));
        }
        return labels;
    }

    /**
     * Counts the streams for each artist.
     *
     * @param streams the streams to count
     * @return a map from artist name to stream count
     */
    private static Map<String, Integer> countStreamsByArtist(List<Stream> streams) {
        Map<String, Integer> artistCount = new HashMap<>();
        for (Stream stream : streams) {
            String artist = stream.getSong().getArtist();
            artistCount.put(artist, artistCount.getOrDefault(artist, 0) + 1);
        }
        return artistCount;
    }
    /*
    private static VBox favoriteArtistsTab(StreamRepository streamRepository,) {
        return AdminPage.<RankRow>reportTab(
                "Artists you listen to most",
                () -> streamRepository.getTopArtists(UserRepository.user_id),
                AdminPage.col("#", "rank", 40),
                AdminPage.col("Artist", "artist", 250),
                AdminPage.col("Streams", "streams", 90));
    }*/
}
