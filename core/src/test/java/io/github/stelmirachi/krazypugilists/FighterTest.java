package io.github.stelmirachi.krazypugilists;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class FighterTest {
    private static final float STEP = 1f / 60f;
    private static final int ONE_SECOND = 60;
    private static final float START_X = 100f;
    /** Allows for tiny float rounding errors. */
    private static final float TOLERANCE = 0.01f;

    @Test
    void holdingRightForOneSecondMovesRight300Pixels() {
        Fighter fighter = new Fighter(START_X);

        hold(fighter, false, true);

        assertEquals(400f, fighter.getX(), TOLERANCE);
    }

    @Test
    void holdingLeftForOneSecondMovesLeft300Pixels() {
        Fighter fighter = new Fighter(START_X);

        hold(fighter, true, false);

        assertEquals(-200f, fighter.getX(), TOLERANCE);
    }

    @Test
    void holdingBothDirectionsStaysInPlace() {
        Fighter fighter = new Fighter(START_X);

        hold(fighter, true, true);

        assertEquals(START_X, fighter.getX(), TOLERANCE);
    }

    @Test
    void holdingNothingStaysInPlace() {
        Fighter fighter = new Fighter(START_X);

        hold(fighter, false, false);

        assertEquals(START_X, fighter.getX(), TOLERANCE);
    }

    /** Runs one second of updates with the given directions held. */
    private static void hold(Fighter fighter, boolean left, boolean right) {
        for (int i = 0; i < ONE_SECOND; i++) {
            fighter.update(STEP, left, right);
        }
    }
}
