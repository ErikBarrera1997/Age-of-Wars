package Controllers;

import DataPath.MapPath;
import Repository.MapRepository;
import Repository.MatchSelectionState;
import javafx.animation.ScaleTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class MapSelectionController {

    private final MapRepository mapRepository = new MapRepository();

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
    private ComboBox<String> cmbMapas;

    @FXML
    private ImageView imgMapa;

    @FXML
    private Label lblPlaceholderMapa;

    @FXML
    private void initialize() {
        cmbMapas.getItems().setAll(mapRepository.getMapNames());
        cmbMapas.valueProperty().addListener((observable, oldValue, newValue) -> mostrarMapaSeleccionado(newValue));

        String selectedMap = MatchSelectionState.getSelectedMap();
        if (selectedMap != null && cmbMapas.getItems().contains(selectedMap)) {
            cmbMapas.getSelectionModel().select(selectedMap);
        } else if (!cmbMapas.getItems().isEmpty()) {
            cmbMapas.getSelectionModel().selectFirst();
        } else {
            actualizarPlaceholder();
        }
    }

    @FXML
    private void onBack() {
        Stage stage = (Stage) btnBack.getScene().getWindow();
        stage.close();
    }

    @FXML
    private void onAccept() {
        MatchSelectionState.setSelectedMap(cmbMapas.getValue());
        Stage stage = (Stage) btnAccept.getScene().getWindow();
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

    private void scale(Button btn, double toScale, int millis) {
        ScaleTransition st = new ScaleTransition(Duration.millis(millis), btn);
        st.setToX(toScale);
        st.setToY(toScale);
        st.play();
    }

    private void mostrarMapaSeleccionado(String mapName) {
        if (mapName == null || mapName.isBlank()) {
            imgMapa.setImage(null);
            actualizarPlaceholder();
            return;
        }

        MapPath selectedMap = mapRepository.getMapsMap().get(mapName);
        if (selectedMap == null || selectedMap.path() == null || selectedMap.path().isBlank()) {
            imgMapa.setImage(null);
            actualizarPlaceholder();
            return;
        }

        imgMapa.setImage(cargarImagen(selectedMap.path()));
        actualizarPlaceholder();
    }

    private Image cargarImagen(String imagePath) {
        try {
            InputStream resourceStream = getClass().getResourceAsStream(imagePath);
            if (resourceStream != null) {
                return new Image(resourceStream);
            }

            String normalizedPath = imagePath.startsWith("/") ? imagePath.substring(1) : imagePath;
            Path ruta = Path.of(normalizedPath);
            if (Files.exists(ruta)) {
                return new Image(ruta.toUri().toString());
            }
        } catch (Exception e) {
            return null;
        }

        return null;
    }

    private void actualizarPlaceholder() {
        boolean hayImagen = imgMapa.getImage() != null;
        lblPlaceholderMapa.setVisible(!hayImagen);
        lblPlaceholderMapa.setManaged(!hayImagen);
    }
}
