package Controllers;

import Repository.MatchData;
import javafx.animation.ScaleTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.List;

public class NewMatchConfirmation {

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
    private Label lblKingdomValue;

    @FXML
    private Label lblMapValue;

    @FXML
    private Label lblRulesValue;

    @FXML
    private Button btnBack;

    @FXML
    private Button btnConfirm;

    private MatchData matchData;

    public void setMatchData(MatchData matchData) {
        this.matchData = matchData;
        updateView();
    }

    @FXML
    private void onBack() {
        Stage stage = (Stage) btnBack.getScene().getWindow();
        stage.close();
    }

    @FXML
    private void onConfirm() {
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

    private void updateView() {
        if (matchData == null || lblKingdomValue == null || lblMapValue == null || lblRulesValue == null) {
            return;
        }

        lblKingdomValue.setText(getDisplayValue(matchData.getKingdomName()));
        lblMapValue.setText(getDisplayValue(matchData.getMapName()));
        lblRulesValue.setText(buildRulesSummary(matchData));
    }

    private String getDisplayValue(String value) {
        return value == null || value.isBlank() ? "Sin seleccionar" : value;
    }

    private String buildRulesSummary(MatchData matchData) {
        List<String> selectedRules = new ArrayList<>();

        if (matchData.isNoAlliances()) {
            selectedRules.add("Sin alianzas");
        }
        if (matchData.isNoExtraIncomes()) {
            selectedRules.add("Inicios acelerado");
        }
        if (matchData.isIrregularity()) {
            selectedRules.add("Regicidio");
        }
        if (matchData.isTruces()) {
            selectedRules.add("Trucos");
        }

        return selectedRules.isEmpty() ? "Sin reglas activadas" : String.join(", ", selectedRules);
    }

    private void scale(Button btn, double toScale, int millis) {
        ScaleTransition st = new ScaleTransition(Duration.millis(millis), btn);
        st.setToX(toScale);
        st.setToY(toScale);
        st.play();
    }
}
