package Controllers;

import javafx.animation.*;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.net.URL;
import java.util.ResourceBundle;

public class MainMenuControllers implements Initializable {

    // ── Estilos de botón (base y estados) ────────────────────────────────────
    private static final String BTN_MENU_BASE =
            "-fx-font-family: 'Georgia';" +
            "-fx-font-size: 13px;" +
            "-fx-background-color: #f5f0d0;" +
            "-fx-border-color: #2c3e1a;" +
            "-fx-border-width: 1.8;" +
            "-fx-border-radius: 20;" +
            "-fx-background-radius: 20;" +
            "-fx-text-fill: #2c3e1a;" +
            "-fx-cursor: hand;";

    private static final String BTN_MENU_HOVER =
            "-fx-font-family: 'Georgia';" +
            "-fx-font-size: 13px;" +
            "-fx-background-color: #c8b84a;" +
            "-fx-border-color: #2c3e1a;" +
            "-fx-border-width: 1.8;" +
            "-fx-border-radius: 20;" +
            "-fx-background-radius: 20;" +
            "-fx-text-fill: #2c3e1a;" +
            "-fx-cursor: hand;";

    private static final String BTN_SALIR_BASE =
            "-fx-font-family: 'Georgia';" +
            "-fx-font-size: 12px;" +
            "-fx-background-color: #f5f0d0;" +
            "-fx-border-color: #2c3e1a;" +
            "-fx-border-width: 1.5;" +
            "-fx-border-radius: 16;" +
            "-fx-background-radius: 16;" +
            "-fx-text-fill: #2c3e1a;" +
            "-fx-cursor: hand;";

    private static final String BTN_SALIR_HOVER =
            "-fx-font-family: 'Georgia';" +
            "-fx-font-size: 12px;" +
            "-fx-background-color: #e05555;" +
            "-fx-border-color: #2c3e1a;" +
            "-fx-border-width: 1.5;" +
            "-fx-border-radius: 16;" +
            "-fx-background-radius: 16;" +
            "-fx-text-fill: white;" +
            "-fx-cursor: hand;";

    // ── Referencias FXML ──────────────────────────────────────────────────────
    @FXML private VBox      leftPanel;
    @FXML private Button    btnNuevaPartida;
    @FXML private Button    btnCargarPartida;
    @FXML private Button    btnSalir;
    @FXML private ImageView mainImageView;
    @FXML private Label     imagePlaceholder;

    // ─────────────────────────────────────────────────────────────────────────
    //  INICIALIZACIÓN
    // ─────────────────────────────────────────────────────────────────────────
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        applyShadowToMenuButtons();
        animatePanelEntry();
        // Para cargar una imagen al inicio, descomenta la siguiente línea:
        // loadImage("/images/portada.png");
    }

    @FXML
    private void onNuevaPartida() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/new.fxml"));
            Scene scene = new Scene(loader.load());

            Stage ownerStage = (Stage) btnNuevaPartida.getScene().getWindow();
            Stage newStage = new Stage();
            newStage.setTitle("Nueva Partida - Age of Wars");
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

    @FXML
    private void onCargarPartida() {

    }

    @FXML
    private void onSalir() {
        System.out.println("[MainMenu] Saliendo...");
        System.exit(0);
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  EVENTOS DE HOVER / PRESS – botones de menú principal
    // ─────────────────────────────────────────────────────────────────────────

    @FXML
    private void onMenuBtnEnter(MouseEvent e) {
        Button btn = (Button) e.getSource();
        btn.setStyle(BTN_MENU_HOVER);
        scale(btn, 1.03, 100);
    }

    @FXML
    private void onMenuBtnExit(MouseEvent e) {
        Button btn = (Button) e.getSource();
        btn.setStyle(BTN_MENU_BASE);
        scale(btn, 1.0, 100);
    }

    @FXML
    private void onMenuBtnPress(MouseEvent e) {
        scale((Button) e.getSource(), 0.96, 80);
    }

    @FXML
    private void onMenuBtnRelease(MouseEvent e) {
        scale((Button) e.getSource(), 1.0, 80);
    }

    @FXML
    private void onSalirEnter(MouseEvent e) {
        btnSalir.setStyle(BTN_SALIR_HOVER);
    }

    @FXML
    private void onSalirExit(MouseEvent e) {
        btnSalir.setStyle(BTN_SALIR_BASE);
    }

    public void loadImage(String resourcePath) {
        URL url = getClass().getResource(resourcePath);
        if (url == null) {
            System.err.println("[MainMenu] No se encontró la imagen: " + resourcePath);
            return;
        }
        mainImageView.setImage(new Image(url.toExternalForm()));
        imagePlaceholder.setVisible(false);
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  HELPERS PRIVADOS
    // ─────────────────────────────────────────────────────────────────────────

    /** Aplica sombra suave a los botones principales del menú. */
    private void applyShadowToMenuButtons() {
        DropShadow shadow = new DropShadow(4, Color.web("#00000033"));
        btnNuevaPartida.setEffect(shadow);
        btnCargarPartida.setEffect(new DropShadow(4, Color.web("#00000033")));
    }

    /**
     * Animación de entrada del panel izquierdo:
     * fade-in + slide desde la izquierda.
     */
    private void animatePanelEntry() {
        leftPanel.setOpacity(0);
        leftPanel.setTranslateX(-20);

        FadeTransition fade = new FadeTransition(Duration.millis(450), leftPanel);
        fade.setFromValue(0);
        fade.setToValue(1);

        TranslateTransition slide = new TranslateTransition(Duration.millis(450), leftPanel);
        slide.setFromX(-20);
        slide.setToX(0);
        slide.setInterpolator(Interpolator.EASE_OUT);

        ParallelTransition pt = new ParallelTransition(fade, slide);
        pt.setDelay(Duration.millis(80));
        pt.play();
    }

    /**
     * Aplica una animación de escala a un botón.
     *
     * @param btn      botón objetivo
     * @param toScale  escala final (ej. 1.03, 0.96, 1.0)
     * @param millis   duración en milisegundos
     */
    private void scale(Button btn, double toScale, int millis) {
        ScaleTransition st = new ScaleTransition(Duration.millis(millis), btn);
        st.setToX(toScale);
        st.setToY(toScale);
        st.play();
    }
}
