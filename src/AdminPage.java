import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.ArrayList;




public class AdminPage {

    private static List<Tab> buildTabs(StreamRepository streamRepository) {
        return List.of(
                new Tab("Top Songs (Last Month)", topSongsTab(streamRepository)),
                new Tab("Top Artists", topArtistsTab(streamRepository)),
                new Tab("Members Who Streamed a Song", membersWhoStreamedSongTab(streamRepository)),
                new Tab("Hourly Streams for a Song", hourlyStreamsTab(streamRepository))
                // tabs for the other querys can go here

        );
    }
    // displays the admin page, self explanatory
    public static VBox createAdminPage(ComboBox<String> navDropDown, StreamRepository streamRepository) {
        VBox adminPage = new VBox(10);
        adminPage.setStyle("-fx-background-color: lightpink;");
        adminPage.setAlignment(Pos.CENTER);
        adminPage.setPadding(new Insets(20));

        Label adminLabel = new Label("Admin Panel");
        adminLabel.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 16));

        TabPane tabs = new TabPane();
        tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        tabs.getTabs().addAll(buildTabs(streamRepository));

        adminPage.getChildren().addAll(adminLabel, tabs, new Label("Navigate to:"), navDropDown);
        return adminPage;
    }


    private static VBox topSongsTab(StreamRepository streamRepository) {
        return reportTab(
                "Top 10 songs by streams in the last month",
                streamRepository::getTopSongsLastMonth,
                col("#", "rank", 40),
                col("Song Title", "title", 220),
                col("Artist", "artist", 200),
                col("Streams", "streams", 90));
    }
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
                "Hourly streams for a particular song",
                streamRepository::getHourlyStreamingTrend,
                col("Hour", "title", 100),
                col("Song Title", "artist", 220),
                col("Streams", "streams", 90));
    }



    public static <T> TableColumn<T, Object> col(String header, String property, double width) {
        TableColumn<T, Object> column = new TableColumn<>(header);
        column.setMinWidth(width);
        column.setCellValueFactory(new PropertyValueFactory<T, Object>(property));
        return column;
    }

    public static void editSong(Connection con, Song song) throws SQLException {



    }


    public static void addSong(Connection con, Song song) throws SQLException{



    }

    // builds a "table tab" is empty then gets passed the querys from StreamRepository
    private static VBox reportTab(String description,
                                  Callable<List<RankRow>> query,
                                  TableColumn<RankRow, ?>... columns) {
        TableView<RankRow> table = new TableView<>();
        table.getColumns().addAll(columns);

        try {
            table.setItems(FXCollections.observableArrayList(query.call()));
        } catch (Exception e) {
            table.setPlaceholder(new Label("Could not load: " + e.getMessage()));
        }

        VBox box = new VBox(10, new Label(description), table);
        box.setPadding(new Insets(10));
        return box;
    }
}


