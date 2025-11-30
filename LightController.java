package app.model.lights;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Manages listeners and dispatches messages from model -> view.
 */
public class LightController {
    private final List<LightEventListener> listeners = new ArrayList<>();

    public void addListener(LightEventListener l) {
        Objects.requireNonNull(l);
        synchronized (listeners) {
            listeners.add(l);
        }
    }

    public void removeListener(LightEventListener l) {
        synchronized (listeners) {
            listeners.remove(l);
        }
    }

    public void notifyListeners(String message) {
        List<LightEventListener> snapshot;
        synchronized (listeners) {
            snapshot = new ArrayList<>(listeners);
        }
        for (LightEventListener l : snapshot) {
            try {
                l.onLightEvent(message);
            } catch (Exception ignored) { /* swallow listener exceptions */ }
        }
    }
}