package gui;

import javafx.application.HostServices;
import javafx.collections.FXCollections;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import obj.Playlist;
import obj.Song;
import repo.PlaylistRepository;
import repo.StreamRepository;
import gui.Session;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PlaylistsPage {

    /**
     * Builds one table per playlist, listing its songs.
     *
     * @param playlistRepository loads the playlists and their songs
     * @param navigator used to reload the page on each visit
     * @param session supplies the logged-in user whose playlists are shown
     * @param hostServices used to open a song's hyperlink in the browser
     * @return the playlists page
     */
    public static VBox create(PlaylistRepository playlistRepository, StreamRepository streamRepository, Navigator navigator, Session session,
                              HostServices hostServices) {
        /* Create the layout and title label for the playlists page */
        VBox playlistsPage = PageLayout.page("lightblue");
        Label playlistsLabel = PageLayout.heading("My Playlists", 16);
        playlistsPage.getChildren().add(playlistsLabel);

        /*  Pagination setup */
        int pageSize = 5;
        int[] page = {0};

        /* Create the container for the playlist entries */
        VBox entries = new VBox(10);
        entries.setAlignment(Pos.CENTER);
        Label countLabel = new Label();
        Button previousButton = new Button("Previous");
        Button nextButton = new Button("Next");
        HBox pager = new HBox(10, previousButton, countLabel, nextButton);
        pager.setAlignment(Pos.CENTER);
        playlistsPage.getChildren().addAll(entries, pager);

        Runnable showPage = () -> { /* Show the current page of the logged-in user's playlists */
            Integer userId = session.getUserId();
            if (userId == null) {
                entries.getChildren().setAll(new Label("Log in to see your playlists."));
                countLabel.setText("");
                previousButton.setDisable(true);
                nextButton.setDisable(true);
                return;
            }
            try {
                /* Get the playlist count for this user and calculate the page count */
                int total = playlistRepository.getPlaylistCount(userId);
                int pageCount = Math.max(1, (total + pageSize - 1) / pageSize);
                page[0] = Math.min(page[0], pageCount - 1);
                List<Playlist> playlists = playlistRepository.getPlaylistPage(userId, page[0] * pageSize, pageSize);
                
                List<Node> rows = new ArrayList<>();
                for (Playlist playlist : playlists) { // The query already returns only this user's playlists
                    rows.add(playlistHeading(playlist));
                    
                    rows.add(songTable(playlist.getSongs(), hostServices, streamRepository, session));
                }
                entries.getChildren().setAll(rows);
                countLabel.setText("Page " + (page[0] + 1) + " of " + pageCount + " (" + total + " playlists)");
                previousButton.setDisable(page[0] == 0);
                nextButton.setDisable(page[0] >= pageCount - 1);
            } catch (SQLException e) { 
                entries.getChildren().setAll(new Label("Couldn't load playlists: " + e.getMessage()));
                countLabel.setText("");
                previousButton.setDisable(true);
                nextButton.setDisable(true);
            }
        };
        /* Set up the navigation buttons */
        previousButton.setOnAction(event -> {
            page[0]--;
            showPage.run();
        });
        /* Set up the next button */
        nextButton.setOnAction(event -> {
            page[0]++;
            showPage.run();
        });
        /* Show the initial page */
        showPage.run();
        /* Reload from the first page each time the page is opened, so it reflects the current login */
        navigator.onShow(Navigator.PLAYLISTS, () -> {
            page[0] = 0;
            showPage.run();
        });

        return playlistsPage;
    }

    /**
     * Builds the heading label for a playlist.
     *
     * @param playlist the playlist to describe
     * @return the heading label
     */
    private static Label playlistHeading(Playlist playlist) {
        // TODO (unassigned): give names to playlists; name is shown here but not yet set on create
        return new Label(playlist.getName() + " (ID: " + playlist.getId()
                + ", Date Created: " + playlist.getDateCreated() + ")");
    }

    /**
     * Builds a table listing the songs in a playlist.
     *
     * @param songs the songs to show
     * @param hostServices used to open a song's hyperlink in the browser
     * @return the song table
     */
    private static TableView<Song> songTable(List<Song> songs, HostServices hostServices, StreamRepository streamRepository, Session session) {
        TableView<Song> songTable = new TableView<>();
        songTable.getColumns().addAll(List.of(
                songColumn("Title", "title"),
                songColumn("Artist", "artist"),
                songColumn("Genre", "genre"),
                songColumn("Release Date", "releaseDate"),
                PageLayout.linkColumn("HyperLink", hostServices, streamRepository, session)));
        songTable.setItems(FXCollections.observableArrayList(songs));
        return songTable;
    }

    /**
     * Creates a table column that shows one property of a song.
     *
     * @param header the column heading
     * @param property the {@link Song} property name to display
     * @return the configured column
     */
    private static TableColumn<Song, String> songColumn(String header, String property) {
        TableColumn<Song, String> column = new TableColumn<>(header);
        column.setCellValueFactory(new PropertyValueFactory<>(property));
        return column;
    }
}
