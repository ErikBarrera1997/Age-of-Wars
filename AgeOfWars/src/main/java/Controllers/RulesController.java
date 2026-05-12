package Controllers;

import Repository.MatchSelectionState;
import javafx.animation.ScaleTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.LinkedHashMap;
import java.util.Map;

public class RulesController {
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
    private Button btnBack;

    @FXML
    private Button btnAccept;

    @FXML
    private CheckBox chkNoAlliances;

    @FXML
    private CheckBox chkNoExtraIncomes;

    @FXML
    private CheckBox chkIrregularity;

    @FXML
    private CheckBox chkTruces;

    @FXML
    private void initialize() {
        chkNoAlliances.setSelected(MatchSelectionState.isNoAlliances());
        chkNoExtraIncomes.setSelected(MatchSelectionState.isNoExtraIncomes());
        chkIrregularity.setSelected(MatchSelectionState.isIrregularity());
        chkTruces.setSelected(MatchSelectionState.isTruces());
    }

    @FXML
    private void onBack() {
        Stage stage = (Stage) btnBack.getScene().getWindow();
        stage.close();
    }

    @FXML
    private void onAccept() {
        saveRulesSelection();
        Map<String, Boolean> selectedRules = getRulesSelectionMap();
        System.out.println("[RulesController] Reglas seleccionadas: " + selectedRules);
        Stage stage = (Stage) btnAccept.getScene().getWindow();
        stage.close();
    }

    private void saveRulesSelection() {
        MatchSelectionState.setNoAlliances(chkNoAlliances.isSelected());
        MatchSelectionState.setNoExtraIncomes(chkNoExtraIncomes.isSelected());
        MatchSelectionState.setIrregularity(chkIrregularity.isSelected());
        MatchSelectionState.setTruces(chkTruces.isSelected());
    }

    //We must to move and perform this function
    public Map<String, Boolean> getRulesSelectionMap() {
        Map<String, Boolean> rulesMap = new LinkedHashMap<>();
        rulesMap.put("Sin alianzas", MatchSelectionState.isNoAlliances());
        rulesMap.put("Inicios escandinavos", MatchSelectionState.isNoExtraIncomes());
        rulesMap.put("Irregularidad", MatchSelectionState.isIrregularity());
        rulesMap.put("Treguas", MatchSelectionState.isTruces());
        return rulesMap;
    }

    @FXML
    private void onButtonEnter(javafx.scene.input.MouseEvent e) {
        Button btn = (Button) e.getSource();
        btn.setStyle(BTN_HOVER);
        scale(btn, 1.03, 100);
    }

    @FXML
    private void onButtonExit(javafx.scene.input.MouseEvent e) {
        Button btn = (Button) e.getSource();
        btn.setStyle(BTN_BASE);
        scale(btn, 1.0, 100);
    }

    @FXML
    private void onButtonPress(javafx.scene.input.MouseEvent e) {
        scale((Button) e.getSource(), 0.96, 80);
    }

    @FXML
    private void onButtonRelease(javafx.scene.input.MouseEvent e) {
        scale((Button) e.getSource(), 1.0, 80);
    }

    private void scale(Button btn, double toScale, int millis) {
        ScaleTransition st = new ScaleTransition(Duration.millis(millis), btn);
        st.setToX(toScale);
        st.setToY(toScale);
        st.play();
    }
}
