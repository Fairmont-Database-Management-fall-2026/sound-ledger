package gui;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import obj.Playlist;
import obj.Song;
import repo.PlaylistRepository;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PlaylistsPage {

    /**
     * Builds one table per playlist, listing its songs.
     *
     * @param playlistRepository loads the playlists and their songs
     * @param navigator used to build the navigation dropdown
     * @return the playlists page
     */
    public static VBox create(PlaylistRepository playlistRepository, Navigator navigator) {
        VBox playlistsPage = new VBox(10);
        playlistsPage.setStyle("-fx-background-color: lightblue;");
        playlistsPage.setAlignment(Pos.CENTER);
        playlistsPage.setPadding(new Insets(20));

        Label playlistsLabel = new Label("My Playlists");
        playlistsLabel.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 16));
        playlistsPage.getChildren().add(playlistsLabel);

        int pageSize = 5;
        int[] page = {0};

        VBox entries = new VBox(10);
        entries.setAlignment(Pos.CENTER);
        Label countLabel = new Label();
        Button previousButton = new Button("Previous");
        Button nextButton = new Button("Next");
        HBox pager = new HBox(10, previousButton, countLabel, nextButton);
        pager.setAlignment(Pos.CENTER);
        playlistsPage.getChildren().addAll(entries, pager);

        Runnable showPage = () -> {
            try {
                int total = playlistRepository.getPlaylistCount();
                int pageCount = Math.max(1, (total + pageSize - 1) / pageSize);
                page[0] = Math.min(page[0], pageCount - 1);
                List<Playlist> playlists = playlistRepository.getPlaylistPage(page[0] * pageSize, pageSize);

                List<Node> rows = new ArrayList<>();
                for (Playlist playlist : playlists) { // Still need to add check for if user ID equals the current user's ID
                    Label playlistLabel = new Label(playlist.getName() + " (ID: " + playlist.getId() + ", Date Created: " + playlist.getDateCreated() + ")");
                    rows.add(playlistLabel);

            TableView<Song> songTable = new TableView<>();
            TableColumn<Song, String> titleColumn = new TableColumn<>("Title");
            TableColumn<Song, String> artistColumn = new TableColumn<>("Artist");
            TableColumn<Song, String> genreColumn = new TableColumn<>("Genre");
            TableColumn<Song, String> releaseDateColumn = new TableColumn<>("Release Date");
            TableColumn<Song, String> hyperLinkColumn = new TableColumn<>("HyperLink");

            titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
            artistColumn.setCellValueFactory(new PropertyValueFactory<>("artist"));
            genreColumn.setCellValueFactory(new PropertyValueFactory<>("genre"));
            releaseDateColumn.setCellValueFactory(new PropertyValueFactory<>("releaseDate"));
            hyperLinkColumn.setCellValueFactory(new PropertyValueFactory<>("hyperLink"));

            songTable.getColumns().addAll(List.of(titleColumn, artistColumn, genreColumn, releaseDateColumn, hyperLinkColumn));
            songTable.setItems(FXCollections.observableArrayList(playlist.getSongs()));
                    rows.add(songTable);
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
        previousButton.setOnAction(event -> {
            page[0]--;
            showPage.run();
        });
        nextButton.setOnAction(event -> {
            page[0]++;
            showPage.run();
        });
        showPage.run();

        Label navigationLabel = new Label("Navigate to:");
        ComboBox<String> dropDownMenu = navigator.createDropDown();
        playlistsPage.getChildren().addAll(navigationLabel, dropDownMenu);

        return playlistsPage;
    }
}
