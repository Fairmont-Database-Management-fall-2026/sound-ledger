import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;


public class UserInfoPage {



    public static VBox CreateUserInfoPage(ComboBox<String> navDropDown,
                                          StreamRepository streamRepository,
                                          ObservableList<Stream> streams){

        //Create the page for the second and fourth queries
        VBox userInfoPage = new VBox(10);
        userInfoPage.setStyle("-fx-background-color: lightcoral;");
        userInfoPage.setAlignment(Pos.CENTER);
        userInfoPage.setPadding(new Insets(20));

        Label userInfoLabel = new Label("User Info");
        userInfoLabel.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, 16));

        TabPane tabs = new TabPane();
        tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        tabs.getTabs().addAll(

                new Tab("Favorite Artists", favoriteArtistsTab(streamRepository))
                // tabs for other member queries can go here
        );

        userInfoPage.getChildren().addAll(userInfoLabel, tabs, new Label("Navigate to:"), navDropDown);
        return userInfoPage;
    }


    private static VBox favoriteArtistsTab(StreamRepository streamRepository) {
        return AdminPage.<RankRow>reportTab(
                "Artists you listen to most",
                () -> streamRepository.getFavoriteArtists(UserRepository.user_id),
                AdminPage.col("#", "rank", 40),
                AdminPage.col("Artist", "artist", 250),
                AdminPage.col("Streams", "streams", 90));
    }


}

