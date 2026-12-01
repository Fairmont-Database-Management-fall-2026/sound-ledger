package gui;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import jdbc.SqlScripts;
import obj.RankRow;
import obj.Song;
import repo.StreamRepository;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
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
                // TODO (Peach): add the admin add/remove members tab here

        );
    }
    /* Creates the admin page layout with tabs */
    public static VBox createAdminPage(StreamRepository streamRepository) {
        /* Create the admin page layout */
        VBox adminPage = PageLayout.page("lightpink");
        /* Create the admin panel heading */
        Label adminLabel = PageLayout.heading("Admin Panel", 16);

        adminPage.getChildren().addAll(adminLabel, buildTabPane(streamRepository));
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

    /* Creates the "Members Who Streamed a Song" tab, with a song title filter */
    private static VBox membersWhoStreamedSongTab(StreamRepository streamRepository) {
        TableView<RankRow> table = new TableView<>();
        table.getColumns().add(col("Song Title", "title", 220));
        table.getColumns().add(col("Member Name", "artist", 200));
        table.getColumns().add(col("Streams", "streams", 90));

        TextField titleField = new TextField();
        titleField.setPromptText("Filter by song title (leave blank for all songs)");
        Button searchButton = new Button("Search");

        Runnable load = () -> fillTable(table,
                () -> streamRepository.getMembersWhoStreamedSong(titleField.getText()));
        searchButton.setOnAction(event -> load.run());
        titleField.setOnAction(event -> load.run());
        load.run();

        HBox searchBar = new HBox(10, titleField, searchButton);
        VBox box = new VBox(10, new Label("Members who streamed a particular song"), searchBar, table);
        box.setPadding(new Insets(10));
        return box;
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

    /**
     * Edits an existing song in the database.
     *
     * @param con an open connection; the caller controls commit and rollback
     * @param song the song to save, with {@code songId} set to the row to update
     * @throws SQLException if the song ID or album ID is missing, no row matches, or the update fails
     */
    public static void editSong(Connection con, Song song) throws SQLException {
        if (song.getSongId() == null) {
            throw new SQLException("Song ID is required to edit a song");
        }
        try (PreparedStatement statement = con.prepareStatement(SqlScripts.load("admin_song_update.sql"))) {
            bindSong(statement, song);
            statement.setInt(7, song.getSongId());
            if (statement.executeUpdate() == 0) {
                throw new SQLException("No song found with ID " + song.getSongId());
            }
        }
    }

    /**
     * Edits an existing album.
     *
     * @param con an open connection; the caller controls commit and rollback
     * @param albumId the album to update
     * @param title the new title
     * @param release the new release date in {@code yyyy-mm-dd} format
     * @param genre the new genre, or {@code null}
     * @param label the new record label
     * @throws SQLException if no album matches or the update fails
     */
    public static void editAlbum(Connection con, int albumId, String title, String release,
                                 String genre, String label) throws SQLException {
        try (PreparedStatement statement = con.prepareStatement(SqlScripts.load("admin_album_update.sql"))) {
            statement.setString(1, title);
            statement.setDate(2, Date.valueOf(release));
            statement.setString(3, genre);
            statement.setString(4, label);
            statement.setInt(5, albumId);
            requireUpdated(statement.executeUpdate(), "album", albumId);
        }
    }

    /**
     * Edits an artist's state and country.
     *
     * @param con an open connection; the caller controls commit and rollback
     * @param artistId the artist to update
     * @param state the new state, or {@code null}
     * @param country the new country
     * @throws SQLException if no artist matches or the update fails
     */
    public static void editArtist(Connection con, int artistId, String state, String country) throws SQLException {
        try (PreparedStatement statement = con.prepareStatement(SqlScripts.load("admin_artist_update.sql"))) {
            statement.setString(1, state);
            statement.setString(2, country);
            statement.setInt(3, artistId);
            requireUpdated(statement.executeUpdate(), "artist", artistId);
        }
    }

    /**
     * Renames a solo artist. Fails if a group still references the old name.
     *
     * @param con an open connection; the caller controls commit and rollback
     * @param artistId the solo artist to rename
     * @param name the new name
     * @throws SQLException if no solo artist matches or the update fails
     */
    public static void renameSoloArtist(Connection con, int artistId, String name) throws SQLException {
        try (PreparedStatement statement = con.prepareStatement(SqlScripts.load("admin_solo_artist_rename.sql"))) {
            statement.setString(1, name);
            statement.setInt(2, artistId);
            requireUpdated(statement.executeUpdate(), "solo artist", artistId);
        }
    }

    /**
     * Renames a group. Fails if a group member link still references the old name.
     *
     * @param con an open connection; the caller controls commit and rollback
     * @param artistId the group to rename
     * @param name the new name
     * @throws SQLException if no group matches or the update fails
     */
    public static void renameGroup(Connection con, int artistId, String name) throws SQLException {
        try (PreparedStatement statement = con.prepareStatement(SqlScripts.load("admin_group_rename.sql"))) {
            statement.setString(1, name);
            statement.setInt(2, artistId);
            requireUpdated(statement.executeUpdate(), "group", artistId);
        }
    }

    /* Throws if an update matched no row */
    private static void requireUpdated(int rowsUpdated, String what, int id) throws SQLException {
        if (rowsUpdated == 0) {
            throw new SQLException("No " + what + " found with ID " + id);
        }
    }

    /**
     * Adds a new song to the database and stores its generated ID on the song.
     *
     * @param con an open connection; the caller controls commit and rollback
     * @param song the song to insert, with {@code albumId} set
     * @throws SQLException if the album ID is missing or the insert fails
     */
    public static void addSong(Connection con, Song song) throws SQLException {
        // TODO (Peach): admin add/remove songs and albums; remove and album methods not written yet
        try (PreparedStatement statement = con.prepareStatement(
                SqlScripts.load("admin_song_insert.sql"), Statement.RETURN_GENERATED_KEYS)) {
            bindSong(statement, song);
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    song.setSongId(keys.getInt(1));
                }
            }
        }
    }

    /**
     * Binds the columns shared by the insert and update scripts, in placeholder order.
     *
     * @param statement the statement to bind
     * @param song the song supplying the values
     * @throws SQLException if binding fails
     */
    private static void bindSong(PreparedStatement statement, Song song) throws SQLException {
        if (song.getAlbumId() == null) {
            throw new SQLException("Album ID is required for a song");
        }
        statement.setString(1, song.getTitle());
        statement.setDate(2, Date.valueOf(song.getReleaseDate()));
        statement.setString(3, song.getGenre());
        statement.setTime(4, Time.valueOf(song.getDuration()));
        statement.setString(5, song.getHyperLink());
        statement.setInt(6, song.getAlbumId());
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


