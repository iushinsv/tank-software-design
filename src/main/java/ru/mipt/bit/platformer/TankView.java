package ru.mipt.bit.platformer;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;

import static ru.mipt.bit.platformer.util.GdxGameUtils.*;

public class TankView {
    private Texture texture;
    private TextureRegion graphics;
    private Rectangle rectangle;

    public TankView(String texturePath) {
        this.texture = new Texture(texturePath);
        this.graphics = new TextureRegion(texture);
        this.rectangle = createBoundingRectangle(graphics);
    }

    public void render(Batch batch, Rectangle rectangle, Direction direction) {
        drawTextureRegionUnscaled(batch, graphics, rectangle, direction.getRotation());
    }

    public Rectangle getRectangle() { return rectangle; }

    public void dispose() {
        texture.dispose();
    }
}
