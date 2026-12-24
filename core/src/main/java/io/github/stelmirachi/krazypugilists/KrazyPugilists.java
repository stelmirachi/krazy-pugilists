package io.github.stelmirachi.krazypugilists;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class KrazyPugilists extends ApplicationAdapter {
    /** Length of one game update, in seconds. */
    private static final float STEP = 1f / 60f;
    /** Longest frame we simulate, in seconds, so a freeze can't cause a huge jump. */
    private static final float MAX_FRAME_TIME = 0.25f;
    /** Size of the game world. The viewport scales it to fit any window. */
    private static final float WORLD_WIDTH = 900f;
    private static final float WORLD_HEIGHT = 600f;
    /** Height of the floor above the bottom of the world. */
    private static final float FLOOR_Y = 50f;

    private SpriteBatch batch;
    private Texture image;
    private Viewport viewport;

    private final Fighter player1 = new Fighter(100f, WORLD_WIDTH);
    private final Fighter player2 = new Fighter(600f, WORLD_WIDTH);
    /** Elapsed time that has not been simulated yet, in seconds. */
    private float accumulator = 0f;

    @Override
    public void create() {
        batch = new SpriteBatch();
        image = new Texture("libgdx.png");
        viewport = new FitViewport(WORLD_WIDTH, WORLD_HEIGHT);
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    @Override
    public void render() {
        accumulator += Math.min(Gdx.graphics.getDeltaTime(), MAX_FRAME_TIME);
        while (accumulator >= STEP) {
            update(STEP);
            accumulator -= STEP;
        }

        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);
        batch.begin();
        batch.draw(image, player1.getX(), FLOOR_Y, Fighter.WIDTH, Fighter.HEIGHT);
        batch.draw(image, player2.getX(), FLOOR_Y, Fighter.WIDTH, Fighter.HEIGHT);
        batch.end();
    }

    /** Advances the game by one fixed step. Changes state only; never draws. */
    private void update(float step) {
        player1.update(step, Gdx.input.isKeyPressed(Input.Keys.A), Gdx.input.isKeyPressed(Input.Keys.D));
        player2.update(step, Gdx.input.isKeyPressed(Input.Keys.J), Gdx.input.isKeyPressed(Input.Keys.L));
    }

    @Override
    public void dispose() {
        batch.dispose();
        image.dispose();
    }
}
