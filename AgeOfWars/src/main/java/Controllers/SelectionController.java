package Controllers;

import Repository.KingdomsRepository;
import Repository.MatchSelectionState;
import javafx.animation.ScaleTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import javafx.util.Duration;

public class SelectionController {

    private final KingdomsRepository kingdomsRepository = new KingdomsRepository();

    private static final String BTN_HOVER = "-fx-font-family: 'Georgia';" +
            "-fx-font-size: 13px;" +
            "-fx-background-color: #c8b84a;" +
            "-fx-border-color: #2c3e1a;" +
            "-fx-border-width: 1.8;" +
            "-fx-border-radius: 20;" +
            "-fx-background-radius: 20;" +
            "-fx-text-fill: #2c3e1a;" +
            "-fx-cursor: hand;";

    private static final String BTN_BASE = "-fx-font-family: 'Georgia';" +
            "-fx-font-size: 13px;" +
            "-fx-background-color: #f5f0d0;" +
            "-fx-border-color: #2c3e1a;" +
            "-fx-border-width: 1.8;" +
            "-fx-border-radius: 20;" +
            "-fx-background-radius: 20;" +
            "-fx-text-fill: #2c3e1a;" +
            "-fx-cursor: hand;";

    @FXML
    private ListView<String> kingdomList;

    @FXML
    private Button btnBack;

    @FXML
    private Button btnAccept;

    /**
     * Initializes all kingdoms to list
     */
    @FXML
    private void initialize() {
        kingdomList.getItems().setAll(kingdomsRepository.getKingdomNames());
        restoreSavedSelection();

        kingdomList.setCellFactory(listView -> new ListCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    setText(item);
                    setGraphic(null);
                }
            }
        });
    }

    @FXML
    private void onBack() {
        Stage stage = (Stage) btnBack.getScene().getWindow();
        stage.close();
    }

    /**
     * Saves the match data with all elements choice
     * Creates a json match data
     */
    @FXML
    private void onAccept() {
        saveSelectedKingdom();
        Stage stage = (Stage) btnAccept.getScene().getWindow();
        stage.close();
    }


    private void saveSelectedKingdom() {
        String selected = kingdomList.getSelectionModel().getSelectedItem();
        MatchSelectionState.setSelectedKingdom(selected);
    }

    private void restoreSavedSelection() {
        String selectedKingdom = MatchSelectionState.getSelectedKingdom();
        if (selectedKingdom != null && !selectedKingdom.isBlank()) {
            kingdomList.getSelectionModel().select(selectedKingdom);
        }
    }

    @FXML
    private void onButtonEnter(MouseEvent e) {
        Button btn = (Button) e.getSource();
        btn.setStyle(BTN_HOVER);
        scale(btn, 1.03, 100);
    }

    @FXML
    private void onButtonExit(MouseEvent e) {
        Button btn = (Button) e.getSource();
        btn.setStyle(BTN_BASE);
        scale(btn, 1.0, 100);
    }

    @FXML
    private void onButtonPress(MouseEvent e) {
        scale((Button) e.getSource(), 0.96, 80);
    }

    @FXML
    private void onButtonRelease(MouseEvent e) {
        scale((Button) e.getSource(), 1.0, 80);
    }

    private void scale(Button btn, double toScale, int millis) {
        ScaleTransition st = new ScaleTransition(Duration.millis(millis), btn);
        st.setToX(toScale);
        st.setToY(toScale);
        st.play();
    }
}
