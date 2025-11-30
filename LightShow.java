package app.model.lights;

import java.util.*;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Timer-driven light show. Toggles lights periodically and notifies controller.
 */
public class LightShow {
    private final List<Light> lights = new ArrayList<>();
    private final LightController controller;
    private final Timer timer = new Timer("LightShowTimer", true);
    private final AtomicBoolean running = new AtomicBoolean(false);

    // private inner task class
    private class BlinkTask extends TimerTask {
        private final Random rnd = new Random();

        @Override
        public void run() {
            if (!running.get()) return;
            // choose a random light and blink it
            if (lights.isEmpty()) return;
            int idx = rnd.nextInt(lights.size());
            Light l = lights.get(idx);
            // blink in a separate short thread so Timer thread isn't blocked by sleep
            new Thread(() -> {
                l.blink(2);
                controller.notifyListeners("Blink: " + l.toString());
            }).start();
        }
    }

    public LightShow(LightController controller) {
        this.controller = controller;
    }

    public LightShow(List<Light> lights, LightController controller) {
        this.controller = controller;
        this.lights.addAll(lights);
    }

    public void addLight(Light l) {
        if (l == null) return;
        lights.add(l);
    }

    /**
     * Start the show with specified period ms.
     */
    public void start(long periodMs) {
        if (running.compareAndSet(false, true)) {
            timer.scheduleAtFixedRate(new BlinkTask(), 0, Math.max(50, periodMs));
            controller.notifyListeners("LightShow started (period=" + periodMs + "ms)");
        }
    }

    public void stop() {
        if (running.compareAndSet(true, false)) {
            timer.cancel();
            controller.notifyListeners("LightShow stopped");
        }
    }

    public void startShow() {
        start(500);
    }

    public void stopShow() {
        stop();
    }

    public boolean isRunning() { return running.get(); }
}