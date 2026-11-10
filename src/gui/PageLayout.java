package gui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;

import java.util.List;

/**
 * Shared layout helpers so every page is built the same way.
 */
final class PageLayout {

    private PageLayout() {
    }

    /**
     * Creates a centered page container with the given background color.
     *
     * @param backgroundColor the CSS color name for the background
     * @return an empty page container
     */
    static VBox page(String backgroundColor) {
        VBox page = new VBox(10);
        page.setStyle("-fx-background-color: " + backgroundColor + ";");
        page.setAlignment(Pos.CENTER);
        page.setPadding(new Insets(20));
        return page;
    }

    /**
     * Creates a bold Arial label used for titles and section headings.
     *
     * @param text the label text
     * @param size the font size
     * @return the styled label
     */
    static Label heading(String text, int size) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", FontWeight.BOLD, FontPosture.REGULAR, size));
        return label;
    }

    /**
     * Builds the "Navigate to:" label and the navigation dropdown shown at the bottom of a page.
     *
     * @param navigator used to build the dropdown
     * @return the label and dropdown, in display order
     */
    static List<Node> navigation(Navigator navigator) {
        ComboBox<String> dropDownMenu = navigator.createDropDown();
        return List.of(new Label("Navigate to:"), dropDownMenu);
    }
}
