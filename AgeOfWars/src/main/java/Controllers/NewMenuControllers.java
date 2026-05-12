package Controllers;

import Repository.MatchData;
import Repository.MatchSelectionState;
import javafx.animation.ScaleTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Duration;

public class NewMenuControllers {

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
    private Button btnAtras;

    @FXML
    private Button btnReino;

    @FXML
    private Button btnMapa;

    @FXML
    private Button btnRules;

    @FXML
    private Button btnCreateMatch;

    @FXML
    private void onReino() {
        openModal("/kingdoms_choose.fxml", btnReino, "Elige tu Reino - Age of Wars");
    }

    @FXML
    private void onMapa() {
        openModal("/map_choose.fxml", btnMapa, "Selecciona un Mapa - Age of Wars");
    }

    @FXML
    private void onRules() {
        openModal("/rules_choose.fxml", btnRules, "Reglas de Partida - Age of Wars");
    }

    @FXML
    private void onCreateMatch() {
        MatchData matchData = buildMatchData();
        openConfirmationModal(matchData);
    }

    @FXML
    private void onAtras() {
        Stage stage = (Stage) btnAtras.getScene().getWindow();
        stage.close();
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

    private void openModal(String fxmlPath, Button sourceButton, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Scene scene = new Scene(loader.load());

            Stage ownerStage = (Stage) sourceButton.getScene().getWindow();
            Stage newStage = new Stage();
            newStage.setTitle(title);
            newStage.setScene(scene);
            newStage.setResizable(false);
            newStage.initOwner(ownerStage);
            newStage.initModality(Modality.APPLICATION_MODAL);
            newStage.centerOnScreen();
            newStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void openConfirmationModal(MatchData matchData) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/new_match_confirmation.fxml"));
            Scene scene = new Scene(loader.load());

            NewMatchConfirmation controller = loader.getController();
            controller.setMatchData(matchData);

            Stage ownerStage = (Stage) btnCreateMatch.getScene().getWindow();
            Stage newStage = new Stage();
            newStage.setTitle("Confirmar Partida - Age of Wars");
            newStage.setScene(scene);
            newStage.setResizable(false);
            newStage.initOwner(ownerStage);
            newStage.initModality(Modality.APPLICATION_MODAL);
            newStage.centerOnScreen();
            newStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private MatchData buildMatchData() {
        MatchData matchData = new MatchData();
        matchData.setKingdomName(MatchSelectionState.getSelectedKingdom());
        matchData.setMapName(MatchSelectionState.getSelectedMap());
        matchData.setNoAlliances(MatchSelectionState.isNoAlliances());
        matchData.setNoExtraIncomes(MatchSelectionState.isNoExtraIncomes());
        matchData.setIrregularity(MatchSelectionState.isIrregularity());
        matchData.setTruces(MatchSelectionState.isTruces());
        return matchData;
    }

    private void scale(Button btn, double toScale, int millis) {
        ScaleTransition st = new ScaleTransition(Duration.millis(millis), btn);
        st.setToX(toScale);
        st.setToY(toScale);
        st.play();
    }
}
