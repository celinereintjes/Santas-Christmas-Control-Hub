package app.model.lights;

import java.util.concurrent.atomic.AtomicBoolean;
import javafx.scene.paint.Color;

/**
 * Implementation of a fairy light
 */
public class FairyLight implements Light {
    private final String id;
    private final AtomicBoolean isOn = new AtomicBoolean(false);
    private final Color color;

    public FairyLight(String id) {
        this.id = id == null ? "?" : id;
        this.color = Color.WHITE;
    }

    public FairyLight(Color color) {
        this.id = color.toString();
        this.color = color;
    }

    @Override
    public void turnOn() {
        isOn.set(true);
        // In JavaFX, you'd call Platform.runLater to update UI; here we just keep state.
    }

    @Override
    public void turnOff() {
        isOn.set(false);
    }

    public boolean isOn() { return isOn.get(); }

    @Override
    public String toString() {
        return "FairyLight[" + id + "]:" + (isOn.get() ? "ON" : "OFF");
    }
}   