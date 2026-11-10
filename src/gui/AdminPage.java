package gui;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import obj.RankRow;
import obj.Song;
import repo.StreamRepository;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.concurrent.Callable;




public class AdminPage {
    /* Builds the tabs for the admin page */
    private static List<Tab> buildTabs(StreamRepository streamRepository) {
        return List.of(
                new Tab("Top Songs (Last Month)", topSongsTab(streamRepository)),
                new Tab("Top Artists", topArtistsTab(streamRepository)),
                new Tab("Members Who Streamed a Song", membersWhoStreamedSongTab(streamRepository)),
                new Tab("Hourly Streams for a Song", hourlyStreamsTab(streamRepository))

                // tabs for the other querys can go here

        );
    }
    /* Creates the admin page layout with navigation dropdown and tabs */
    public static VBox createAdminPage(ComboBox<String> navDropDown, StreamRepository streamRepository) {
        /* Create the admin page layout */
        VBox adminPage = PageLayout.page("lightpink");
        /* Create the admin panel heading */
        Label adminLabel = PageLayout.heading("Admin Panel", 16);

        adminPage.getChildren().addAll(adminLabel, buildTabPane(streamRepository), new Label("Navigate to:"), navDropDown);
        return adminPage;
    }

    /**
     * Builds the tab pane that holds the report tabs.
     *
     * @param streamRepository used by the report tabs to load their data
     * @return the tab pane
     */
    private static TabPane buildTabPane(StreamRepository streamRepository) {
        TabPane tabs = new TabPane();
        tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        tabs.getTabs().addAll(buildTabs(streamRepository));
        return tabs;
    }
    /* Creates the "Top Songs" tab for the admin page */
    private static VBox topSongsTab(StreamRepository streamRepository) {
        return reportTab(
                "Top 10 songs by streams in the last month",
                streamRepository::getTopSongsLastMonth,
                col("#", "rank", 40),
                col("Song Title", "title", 220),
                col("Artist", "artist", 200),
                col("Streams", "streams", 90));
    }
    /* Creates the "Top Artists" tab for the admin page */
    private static VBox topArtistsTab(StreamRepository streamRepository) {
        return reportTab(
                "Artists ranked by total streams",
                streamRepository::getTopArtists,
                col("#", "rank", 40),
                col("Artist", "artist", 250),
                col("Streams", "streams", 90));
    }

    private static VBox membersWhoStreamedSongTab(StreamRepository streamRepository) {
        return reportTab(
                "Members who streamed a particular song",
                streamRepository::getMembersWhoStreamedSong,
                col("Song Title", "title", 220),
                col("Member Name", "artist", 200),
                col("Streams", "streams", 90));
    }
    private static VBox hourlyStreamsTab(StreamRepository streamRepository) {
        return reportTab(
                "Hourly streaming trend (last 24 hours)",
                streamRepository::getHourlyStreamingTrend,
                col("Hour", "hour", 100),
                col("Song Title", "title", 220),
                col("Streams", "streams", 90));
    }

    /* Creates a table column for the report tabs */
    public static <T> TableColumn<T, Object> col(String header, String property, double width) {
        TableColumn<T, Object> column = new TableColumn<>(header);
        column.setMinWidth(width);
        column.setCellValueFactory(new PropertyValueFactory<T, Object>(property));
        return column;
    }

    /* Edits an existing song in the database */
    public static void editSong(Connection con, Song song) throws SQLException {
        //TODO: Implement editing an existing song in the database
    }


    /* Adds a new song to the database */
    public static void addSong(Connection con, Song song) throws SQLException{
        //TODO: Implement adding a new song to the database
    }

    // builds a "table tab" is empty then gets passed the querys from StreamRepository
    @SafeVarargs
    public static VBox reportTab(String description,
                                 Callable<List<RankRow>> query,
                                 TableColumn<RankRow, ?>... columns) {
        TableView<RankRow> table = new TableView<>();
        table.getColumns().addAll(columns);
        fillTable(table, query);

        VBox box = new VBox(10, new Label(description), table);
        box.setPadding(new Insets(10));
        return box;
    }

    /**
     * Fills a table with the rows returned by a query. If the query fails, shows an error placeholder instead.
     *
     * @param table the table to fill
     * @param query the query that supplies the rows
     */
    private static void fillTable(TableView<RankRow> table, Callable<List<RankRow>> query) {
        try { /* Attempt to fetch and display the data */
            table.setItems(FXCollections.observableArrayList(query.call()));
        } catch (Exception e) { /* Handle any exceptions that occur while fetching the data */
            table.setPlaceholder(new Label("Could not load: " + e.getMessage()));
        }
    }
}


