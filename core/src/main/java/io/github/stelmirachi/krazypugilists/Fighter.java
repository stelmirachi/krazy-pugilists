package io.github.stelmirachi.krazypugilists;

/** A fighter's state and movement rules. Has no libGDX code, so it can be tested without a window. */
public class Fighter {
    /** Horizontal speed, in pixels per second. */
    private static final float MOVE_SPEED = 300f;
    private float x;

    public Fighter(float x) {
        this.x = x;
    }

    /** Advances the fighter by one step, in seconds. Holding both directions cancels out. */
    public void update(float step, boolean left, boolean right) {
        if (left) {
            x -= MOVE_SPEED * step;
        }
        if (right) {
            x += MOVE_SPEED * step;
        }
    }

    public float getX() {
        return x;
    }
}
