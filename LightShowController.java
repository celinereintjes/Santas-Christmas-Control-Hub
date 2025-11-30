package app.controller;
import app.model.lights.*;
import javafx.application.Platform;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.effect.DropShadow;

import java.util.Arrays;

public class LightShowController implements LightEventListener {

    private final Circle light1 = new Circle(15, Color.GRAY);
    private final Circle light2 = new Circle(15, Color.GRAY);
    private final Circle light3 = new Circle(15, Color.GRAY);

    private final TextArea logArea = new TextArea();

    private final FairyLight l1 = new FairyLight(Color.RED);
    private final FairyLight l2 = new FairyLight(Color.GREEN);
    private final FairyLight l3 = new FairyLight(Color.BLUE);

    private final LightController controller = new LightController();
    private final LightShow show;

    public LightShowController() {
        controller.addListener(this);
        show = new LightShow(Arrays.asList(l1, l2, l3), controller);
    }

    public Pane getView() {
        light1.setEffect(new DropShadow(20, Color.WHITE));
        light2.setEffect(new DropShadow(20, Color.WHITE));
        light3.setEffect(new DropShadow(20, Color.WHITE));

        Button start = new Button("✨ Start Show");
        Button stop = new Button("🛑 Stop Show");

        start.setOnAction(e -> startShow());
        stop.setOnAction(e -> stopShow());

        HBox lights = new HBox(25, light1, light2, light3);
        lights.setStyle("-fx-alignment:center; -fx-padding:10;");

        VBox layout = new VBox(15,
                new Label("✨ Christmas Light Show"),
                lights,
                new HBox(10, start, stop),
                logArea
        );

        layout.setStyle("-fx-padding:20;");
        logArea.setPrefHeight(220);

        return layout;
    }

    public void startShow() {
        show.startShow();
        log("✨ Show started");
    }

    public void stopShow() {
        show.stopShow();
        log("🛑 Show stopped");
    }

    public void setPattern(String pattern) {
        log("🎨 Pattern set to: " + pattern);
    }

    public boolean isShowRunning() {
        return show.isRunning();
    }

    public void pauseShow() {
        show.stopShow();
        log("⏸ Show paused");
    }

    @Override
    public void onLightEvent(String message) {
        Platform.runLater(() -> {
            log(message);
            updateColors();
        });
    }

    private void updateColors() {
        light1.setFill(l1.isOn() ? Color.RED : Color.GRAY);
        light2.setFill(l2.isOn() ? Color.GREEN : Color.GRAY);
        light3.setFill(l3.isOn() ? Color.BLUE : Color.GRAY);
    }

    private void log(String msg) {
        logArea.appendText(msg + "\n");
    }
}
