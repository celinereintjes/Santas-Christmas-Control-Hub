package app.view;

import app.controller.LightShowController;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * JavaFX pane for controlling light shows
 */
public class LightShowPane extends VBox {
    private LightShowController controller;
    private Label statusLabel;
    private Button startButton;
    private Button stopButton;
    private Button pauseButton;
    private ComboBox<String> patternComboBox;

    public LightShowPane(LightShowController controller) {
        this.controller = controller;
        initializeComponents();
        layoutComponents();
    }

    private void initializeComponents() {
        statusLabel = new Label("Status: Stopped");
        startButton = new Button("Start Show");
        stopButton = new Button("Stop Show");
        pauseButton = new Button("Pause Show");
        
        patternComboBox = new ComboBox<>();
        patternComboBox.getItems().addAll("default", "blink", "wave", "sparkle");
        patternComboBox.setValue("default");

        startButton.setOnAction(e -> {
            controller.startShow();
            updateStatus();
        });

        stopButton.setOnAction(e -> {
            controller.stopShow();
            updateStatus();
        });

        pauseButton.setOnAction(e -> {
            controller.pauseShow();
            updateStatus();
        });

        patternComboBox.setOnAction(e -> {
            controller.setPattern(patternComboBox.getValue());
        });
    }

    private void layoutComponents() {
        this.setSpacing(10);
        
        HBox buttonBox = new HBox(10);
        buttonBox.getChildren().addAll(startButton, pauseButton, stopButton);

        this.getChildren().addAll(
            new Label("Light Show Control"),
            statusLabel,
            new Label("Pattern:"),
            patternComboBox,
            buttonBox
        );
    }

    private void updateStatus() {
        String status = controller.isShowRunning() ? "Running" : "Stopped";
        statusLabel.setText("Status: " + status);
    }
}
