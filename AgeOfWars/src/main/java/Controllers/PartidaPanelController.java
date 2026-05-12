package Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;

import java.io.InputStream;

public class PartidaPanelController {

    @FXML
    private Button tabPartida;

    @FXML
    private Button tabEstadisticas;

    @FXML
    private Button tabReino;

    @FXML
    private Button tabTrucos;

    @FXML
    private Label lblTituloLateral;

    @FXML
    private Label lblSubtituloLateral;

    @FXML
    private CheckBox chkOpcionUno;

    @FXML
    private CheckBox chkOpcionDos;

    @FXML
    private CheckBox chkOpcionTres;

    @FXML
    private Label lblOpcionUno;

    @FXML
    private Label lblOpcionDos;

    @FXML
    private Label lblOpcionTres;

    @FXML
    private Button btnAccionLateral;

    @FXML
    private StackPane visorImagenContainer;

    @FXML
    private ImageView visorImagen;

    @FXML
    private Label lblPlaceholderImagen;

    @FXML
    private void initialize() {
        actualizarPlaceholder();
    }

    public void setImagen(Image image) {
        visorImagen.setImage(image);
        actualizarPlaceholder();
    }

    public void setImagen(String resourcePath) {
        if (resourcePath == null || resourcePath.isBlank()) {
            setImagen((Image) null);
            return;
        }

        InputStream imageStream = getClass().getResourceAsStream(resourcePath);
        if (imageStream == null) {
            setImagen((Image) null);
            return;
        }

        Image image = new Image(imageStream);
        setImagen(image);
    }

    public ImageView getVisorImagen() {
        return visorImagen;
    }

    private void actualizarPlaceholder() {
        boolean hayImagen = visorImagen.getImage() != null;
        lblPlaceholderImagen.setVisible(!hayImagen);
        lblPlaceholderImagen.setManaged(!hayImagen);
    }
}
