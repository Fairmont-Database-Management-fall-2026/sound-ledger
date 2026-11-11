package gui;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import obj.RankRow;
import obj.Stream;
import repo.StreamRepository;
import javafx.scene.control.TableColumn;

import java.sql.SQLException;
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
    public static VBox create(Navigator navigator, StreamRepository streamRepository, Session session) {
        VBox userInfoPage = PageLayout.page("lightcoral");
        Label userInfoLabel = PageLayout.heading("User Information", 16);

        TableView<RankRow> historyTable = buildHistoryTable();

        TabPane tabs = new TabPane();
        tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        tabs.getTabs().add(new Tab("History", tabContent("Your streams, newest first", historyTable)));

        userInfoPage.getChildren().addAll(
                PageLayout.heading("My Streaming History", 14),
                historyTable);

        navigator.onShow(Navigator.USER_INFO,
                () -> loadHistory(historyTable, streamRepository, session));


        userInfoPage.getChildren().addAll(userInfoLabel, tabs);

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

    private static TableView<RankRow> buildHistoryTable() {
        TableView<RankRow> table = new TableView<>();
        TableColumn<RankRow, String> dateCol = new TableColumn<>("Date");
        dateCol.setMinWidth(100);
        dateCol.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getHour().substring(0, 10)));   // 2026-11-03

        TableColumn<RankRow, String> timeCol = new TableColumn<>("Time Stamp");
        timeCol.setMinWidth(80);
        timeCol.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getHour().substring(11)));      // 13:20

        TableColumn<RankRow, String> positionCol = new TableColumn<>("Position");
        positionCol.setMinWidth(90);
        positionCol.setCellValueFactory(c -> {
            long sec = c.getValue().getStreams();
            return new SimpleStringProperty(sec < 0 ? "Finished"
                    : String.format("%d:%02d", sec / 60, sec % 60));
        });
        table.getColumns().add(positionCol);

        table.getColumns().add(dateCol);
        table.getColumns().add(timeCol);
        table.getColumns().add(AdminPage.col("Song Title", "title", 220));
        table.getColumns().add(AdminPage.col("Artist", "artist", 200));
        return table;
    }


    private static VBox tabContent(String description, TableView<RankRow> table) {
        VBox box = new VBox(10, new Label(description), table);
        box.setPadding(new Insets(10));
        return box;
    }

    private static void loadHistory(TableView<RankRow> table, StreamRepository streamRepository, Session session) {
        Integer userId = session.getUserId();
        if (userId == null) {
            table.getItems().clear();
            return;
        }
        try {
            table.setItems(FXCollections.observableArrayList(streamRepository.getStreamHistory(userId)));
        } catch (SQLException e) {
            table.getItems().clear();
            table.setPlaceholder(new Label("Could not load history: " + e.getMessage()));
        }
    }



}
