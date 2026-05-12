package Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class NewGameController {

    @FXML
    private Button btnAtras;

    @FXML
    private void onAtras() {
        Stage stage = (Stage) btnAtras.getScene().getWindow();
        stage.close();
    }


}
