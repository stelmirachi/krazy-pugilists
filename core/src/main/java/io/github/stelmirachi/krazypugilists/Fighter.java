package io.github.stelmirachi.krazypugilists;

/** A fighter's state and movement rules. Has no libGDX code, so it can be tested without a window. */
public class Fighter {
    /** Fighter size, in pixels. */
    public static final float WIDTH = 100f;
    public static final float HEIGHT = 150f;
    /** Horizontal speed, in pixels per second. */
    private static final float MOVE_SPEED = 300f;

    private final float worldWidth;
    /** Position of the fighter's left edge. */
    private float x;

    public Fighter(float x, float worldWidth) {
        this.x = x;
        this.worldWidth = worldWidth;
    }

    /** Advances the fighter by one step, in seconds. Holding both directions cancels out, and the screen edges stop it. */
    public void update(float step, boolean left, boolean right) {
        if (left) {
            x -= MOVE_SPEED * step;
        }
        if (right) {
            x += MOVE_SPEED * step;
        }
        x = Math.max(0f, Math.min(x, worldWidth - WIDTH));
    }

    public float getX() {
        return x;
    }
}
