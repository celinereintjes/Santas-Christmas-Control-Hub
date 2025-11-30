package app.model.lights;

/**
 * Interface for Christmas lights
 */
public interface Light {
    void turnOn();
    void turnOff();
    default void blink(int times) {
        if (times <= 0) return;
        try {
            for (int i = 0; i < times; i++) {
                turnOn();
                Thread.sleep(150);
                turnOff();
                Thread.sleep(150);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    static Light alwaysOn() {
        return new Light() {
            @Override
            public void turnOn() { /* stays on */ }
            @Override
            public void turnOff() { /* ignore */ }
            @Override
            public String toString() { return "AlwaysOnLight"; }
        };
    }
}
