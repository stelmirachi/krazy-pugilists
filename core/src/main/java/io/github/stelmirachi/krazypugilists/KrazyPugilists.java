package io.github.stelmirachi.krazypugilists;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class KrazyPugilists extends ApplicationAdapter {
    /** Length of one game update, in seconds. */
    private static final float STEP = 1f / 60f;
    /** Longest frame we simulate, in seconds, so a freeze can't cause a huge jump. */
    private static final float MAX_FRAME_TIME = 0.25f;

    private SpriteBatch batch;
    private Texture image;

    private final Fighter fighter = new Fighter(100f);
    /** Elapsed time that has not been simulated yet, in seconds. */
    private float accumulator = 0f;

    @Override
    public void create() {
        batch = new SpriteBatch();
        image = new Texture("libgdx.png");
    }

    @Override
    public void render() {
        accumulator += Math.min(Gdx.graphics.getDeltaTime(), MAX_FRAME_TIME);
        while (accumulator >= STEP) {
            update(STEP);
            accumulator -= STEP;
        }

        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
        batch.begin();
        batch.draw(image, fighter.getX(), 210);
        batch.end();
    }

    /** Advances the game by one fixed step. Changes state only; never draws. */
    private void update(float step) {
        boolean left = Gdx.input.isKeyPressed(Input.Keys.A);
        boolean right = Gdx.input.isKeyPressed(Input.Keys.D);
        fighter.update(step, left, right);
    }

    @Override
    public void dispose() {
        batch.dispose();
        image.dispose();
    }
}
