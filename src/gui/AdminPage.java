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
import javafx.scene.control.Button;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import jdbc.SqlScripts;
import obj.RankRow;
import obj.Song;
import repo.StreamRepository;
import repo.SongRepository;
import repo.UserRepository;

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
    private static List<Tab> buildTabs(StreamRepository streamRepository, SongRepository songRepository, UserRepository userRepository, Navigator navigator) {
        return List.of(
                new Tab("Top Songs (Last Month)", topSongsTab(streamRepository)),
                new Tab("Top Artists", topArtistsTab(streamRepository)),
                new Tab("Members Who Streamed a Song", membersWhoStreamedSongTab(streamRepository)),
                new Tab("Hourly Streams for a Song", hourlyStreamsTab(streamRepository)),
                new Tab("Add/Remove Songs", addRemoveSongTab(songRepository)),
                new Tab("Add/Remove Albums", addRemoveAlbumTab(songRepository)),
                new Tab("Add/Remove Members", addRemoveMemberTab(userRepository, navigator))

        );
    }
    /* Creates the admin page layout with tabs */
    public static VBox createAdminPage(StreamRepository streamRepository, SongRepository songRepository, UserRepository userRepository, Navigator navigator) {
        /* Create the admin page layout */
        VBox adminPage = PageLayout.page("lightpink");
        /* Create the admin panel heading */
        Label adminLabel = PageLayout.heading("Admin Panel", 16);

        adminPage.getChildren().addAll(adminLabel, buildTabPane(streamRepository, songRepository, userRepository, navigator));
        return adminPage;
    }

    /**
     * Builds the tab pane that holds the report tabs.
     *
     * @param streamRepository used by the report tabs to load their data
     * @param songRepository used by the add/remove tabs to perform their respective actions
     * @return the tab pane
     */
    private static TabPane buildTabPane(StreamRepository streamRepository, SongRepository songRepository, UserRepository userRepository, Navigator navigator) {
        TabPane tabs = new TabPane();
        tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        tabs.getTabs().addAll(buildTabs(streamRepository, songRepository, userRepository, navigator));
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
    private static VBox addRemoveSongTab(SongRepository songRepository) {
        VBox removeSongBox = removeSongBox(songRepository);
        VBox addSongBox = addSongBox(songRepository);
        
        VBox box = new VBox(10);
        box.setPadding(new Insets(10));
        box.getChildren().addAll(
            removeSongBox,
            addSongBox);
        return box;
    }

    private static VBox addRemoveAlbumTab(SongRepository songRepository) {
        Label description = new Label("Add or remove albums from the database");

        VBox removeAlbumBox = removeAlbumBox(songRepository);
        VBox addAlbumBox = addAlbumBox(songRepository);

        VBox box = new VBox(10);
        box.setPadding(new Insets(10));
        box.getChildren().addAll(
            removeAlbumBox,
            addAlbumBox);
        return box;
    }
    private static VBox addRemoveMemberTab(UserRepository userRepository, Navigator navigator) {

        Label removeMemberLabel = new Label("Remove a member from the database");
        TextField userIdField = new TextField();
        userIdField.setPromptText("User ID");

        Button removeButton = new Button("Remove Member");

        Label messageLabel = new Label();
        removeButton.setOnAction(event -> {
            try {
                int userId = Integer.parseInt(userIdField.getText());
                userRepository.adminRemoveUser(userId);
                messageLabel.setText("Member removed successfully");
            } catch (NumberFormatException e) {
                messageLabel.setText("Invalid user ID");
            } catch (SQLException e) {
                messageLabel.setText("Failed to remove member: " + e.getMessage());
            }
        });

        VBox addMemberBox = CreateUserPage.create(userRepository, navigator, true);

        VBox box = new VBox(10);
        box.setPadding(new Insets(10));
        box.getChildren().addAll(
            removeMemberLabel,
            userIdField,
            removeButton,
            messageLabel,
            addMemberBox);
        return box;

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

    public static VBox removeSongBox(SongRepository songRepository) {
        Label description = new Label("Add or remove songs from the database");

        Label removeSongLabel = PageLayout.heading("Remove Song", 12);
        TextField songIdRemoveField = new TextField();
        songIdRemoveField.setPromptText("Enter the song ID to remove");

        Button removeSongButton = new Button("Remove Song");

        Label messageLabel = new Label();

        removeSongButton.setOnAction(event -> {
            String songIdText = songIdRemoveField.getText().trim();
            if (songIdText.isEmpty()) {
                messageLabel.setText("Please enter a song ID.");
            } else {
                try {
                    int songId = Integer.parseInt(songIdText);
                    String message = songRepository.removeSong(songId);
                    messageLabel.setText(message);
                } catch (NumberFormatException e) {
                    messageLabel.setText("Invalid song ID.");
                } catch (SQLException e) {
                    messageLabel.setText("Error removing song: " + e.getMessage());
                }
            }
        });
        VBox box = new VBox(10, 
            description, 
            removeSongLabel, 
            songIdRemoveField, 
            removeSongButton, 
            messageLabel);
        box.setPadding(new Insets(10));
        return box;
    }

    public static VBox addSongBox(SongRepository songRepository) {
        Label addSongLabel = PageLayout.heading("Add Song", 12);
        TextField songNameAddField = new TextField();
        songNameAddField.setPromptText("Enter the song name to add");

        TextField songArtistField = new TextField();
        songArtistField.setPromptText("Enter the song artist");

        TextField songReleaseField = new TextField();
        songReleaseField.setPromptText("Enter the song release date (YYYY-MM-DD)");

        TextField songGenreField = new TextField();
        songGenreField.setPromptText("Enter the song genre");

        TextField songURLField = new TextField();
        songURLField.setPromptText("Enter the song URL");

        TextField songDurationField = new TextField();
        songDurationField.setPromptText("Enter the song duration (HH:MM:SS)");

        TextField songAlbumIdField = new TextField();
        songAlbumIdField.setPromptText("Enter the song's corresponding Album ID");

        TextField songWriterIdField = new TextField();
        songWriterIdField.setPromptText("Enter the song writer ID");

        Button addSongButton = new Button("Add Song");

        Label messageLabelTwo = new Label();

        addSongButton.setOnAction(event -> {
            String songNameText = songNameAddField.getText().trim();
            String songArtistText = songArtistField.getText().trim();
            String songReleaseText = songReleaseField.getText().trim();
            String songGenreText = songGenreField.getText().trim();
            String songURLText = songURLField.getText().trim();
            String songDurationText = songDurationField.getText().trim();
            String songAlbumIdText = songAlbumIdField.getText().trim();
            String songWriterId = songWriterIdField.getText().trim();
            if (songNameText.isEmpty() || songArtistText.isEmpty() || songReleaseText.isEmpty() || songGenreText.isEmpty() || songURLText.isEmpty() || songAlbumIdText.isEmpty() || songWriterId.isEmpty()) {
                messageLabelTwo.setText("Please enter all information.");
            } else {
                try {
                    Song song = new Song(
                        0,
                        songNameText,
                        songArtistText,
                        songGenreText,
                        songReleaseText,
                        songURLText
                    );
                    song.setAlbumId(Integer.parseInt(songAlbumIdText));
                    song.setDuration(songDurationText);
                    songRepository.addSong(song, Integer.parseInt(songWriterId));
                    messageLabelTwo.setText("Song added successfully.");
                } catch (NumberFormatException e) {
                    messageLabelTwo.setText("Album ID and writer ID must be numbers.");
                } catch (SQLException e) {
                    messageLabelTwo.setText("Error adding song: " + e.getMessage());
                }
            }
        });

        VBox box = new VBox(10, 
            addSongLabel, 
            songNameAddField, 
            songArtistField,
            songReleaseField, 
            songGenreField, 
            songURLField, 
            songDurationField, 
            songAlbumIdField, 
            songWriterIdField,
            addSongButton,
            messageLabelTwo);
        box.setPadding(new Insets(10));
        return box;
    }

    public static VBox removeAlbumBox(SongRepository songRepository) {
        Label removeAlbumLabel = new Label("Remove Album");
        TextField albumIdField = new TextField();
        albumIdField.setPromptText("Album ID");

        Button removeAlbumButton = new Button("Remove Album");
        Label messageLabel = new Label();

        removeAlbumButton.setOnAction(event -> {
            String albumIdText = albumIdField.getText().trim();
            if (albumIdText.isEmpty()) {
                messageLabel.setText("Please enter the album ID.");
            } else {
                try {
                    int albumId = Integer.parseInt(albumIdText);
                    String result = songRepository.removeAlbum(albumId);
                    messageLabel.setText(result);
                } catch (NumberFormatException e) {
                    messageLabel.setText("Invalid album ID.");
                } catch (SQLException e) {
                    messageLabel.setText("Error removing album: " + e.getMessage());
                }
            }
        });

        VBox box = new VBox(10, removeAlbumLabel, albumIdField, removeAlbumButton, messageLabel);
        box.setPadding(new Insets(10));
        return box;
    }

    public static VBox addAlbumBox(SongRepository songRepository) {
        Label addAlbumLabel = new Label("Add Album");
        TextField titleField = new TextField();
        titleField.setPromptText("Title");
        TextField releaseField = new TextField();
        releaseField.setPromptText("Release Date (YYYY-MM-DD)");
        TextField genreField = new TextField();
        genreField.setPromptText("Genre");
        TextField labelField = new TextField();
        labelField.setPromptText("Label");

        Button addAlbumButton = new Button("Add Album");
        Label messageLabel = new Label();

        addAlbumButton.setOnAction(event -> {
            String titleText = titleField.getText().trim();
            String releaseText = releaseField.getText().trim();
            String genreText = genreField.getText().trim();
            String labelText = labelField.getText().trim();

            if (titleText.isEmpty() || releaseText.isEmpty() || genreText.isEmpty() || labelText.isEmpty()) {
                messageLabel.setText("Please fill in all fields.");
            } else {
                try {
                    songRepository.addAlbum(titleText, releaseText, genreText, labelText);
                    messageLabel.setText("Album added successfully.");
                } catch (NumberFormatException e) {
                    messageLabel.setText("Invalid album ID.");
                } catch (SQLException e) {
                    messageLabel.setText("Error adding album: " + e.getMessage());
                }
            }
        });

        VBox box = new VBox(10, 
            addAlbumLabel,
             titleField, 
             releaseField, 
             genreField, 
             labelField, 
             addAlbumButton, 
             messageLabel);
        box.setPadding(new Insets(10));
        return box;
    }
}


