package gui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import obj.Song;
import repo.SongRepository;

import java.util.List;

public class BrowsePage {

    /**
     * Builds the page for searching and browsing songs.
     *
     * @param songRepository used to search and load songs
     * @param navigator used to build the navigation dropdown
     * @return the browse page
     */
    public static VBox create(SongRepository songRepository, Navigator navigator) {
        VBox browsePage = new VBox(10);
        browsePage.setStyle("-fx-background-color: lightgreen;");
        browsePage.setAlignment(Pos.CENTER);
        browsePage.setPadding(new Insets(20));

        Label browseLabel = new Label("Browse Collection");
        browseLabel.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 16));

        Label searchLabel = new Label("Search");
        searchLabel.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 12));
        TextField searchField = new TextField();
        searchField.setPromptText("Enter your search term");
        ComboBox<String> searchCategoryComboBox = new ComboBox<>();
        searchCategoryComboBox.getItems().addAll("Title", "Artist", "Genre", "Release Date");
        searchCategoryComboBox.setPromptText("Select category");
        searchCategoryComboBox.setValue("Title");

        Label dbMessageLabel = new Label();

        ObservableList<Song> songsList = FXCollections.observableArrayList();

        Button searchButton = new Button("Search");
        searchButton.setOnAction(event -> {
            String term = searchField.getText();
            String category = searchCategoryComboBox.getValue();
            try {
                songsList.setAll(songRepository.search(term, category));
                dbMessageLabel.setText("");
            } catch (Exception e) {
                dbMessageLabel.setText("Search failed: " + e.getMessage());
            }
        });

        TableView<Song> table = new TableView<>();
        //Please don't get rid of <> in a commit my maven build, it ensures type safety for the TableView columns
        TableColumn<Song, String> songTitleColumn = new TableColumn<>("Song Title");
        TableColumn<Song, String> artistColumn = new TableColumn<>("Artist");
        TableColumn<Song, String> genreColumn = new TableColumn<>("Genre");
        TableColumn<Song, String> releaseDateColumn = new TableColumn<>("Release Date");
        TableColumn<Song, String> hyperLinkColumn = new TableColumn<>("Hyperlink");

        songTitleColumn.setMinWidth(150);
        artistColumn.setMinWidth(150);
        genreColumn.setMinWidth(100);
        releaseDateColumn.setMinWidth(100);
        hyperLinkColumn.setMinWidth(200);

        songTitleColumn.setCellValueFactory(new PropertyValueFactory<Song, String>("title"));
        artistColumn.setCellValueFactory(new PropertyValueFactory<Song, String>("artist"));
        genreColumn.setCellValueFactory(new PropertyValueFactory<Song, String>("genre"));
        releaseDateColumn.setCellValueFactory(new PropertyValueFactory<Song, String>("releaseDate"));
        hyperLinkColumn.setCellValueFactory(new PropertyValueFactory<Song, String>("hyperLink"));

        table.setItems(songsList);
        table.getColumns().addAll(List.of(songTitleColumn, artistColumn, genreColumn, releaseDateColumn, hyperLinkColumn));

        // pull the full song list from the DB the first time this page is built
        try {
            songsList.setAll(songRepository.getAllSongs());
        } catch (Exception e) {
            dbMessageLabel.setText("Couldn't load songs: " + e.getMessage());
        }

        Label navigationLabel = new Label("Navigate to:");
        ComboBox<String> dropDownMenu = navigator.createDropDown();

        browsePage.getChildren().addAll(
                browseLabel,
                searchLabel,
                searchField,
                searchCategoryComboBox,
                searchButton,
                dbMessageLabel,
                table,
                navigationLabel,
                dropDownMenu);

        return browsePage;
    }
}
