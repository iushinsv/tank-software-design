package ru.mipt.bit.platformer;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;

import static ru.mipt.bit.platformer.util.GdxGameUtils.*;

public class Obstacle {
    private GridPoint2 position;
    private Texture texture;
    private TextureRegion graphics;
    private Rectangle rectangle;

    public Obstacle(GridPoint2 position, String texturePath) {
        this.position = new GridPoint2(position);
        this.texture = new Texture(texturePath);
        this.graphics = new TextureRegion(texture);
        this.rectangle = createBoundingRectangle(graphics);
    }

    public void render(Batch batch, TiledMapTileLayer tileLayer) {
        moveRectangleAtTileCenter(tileLayer, rectangle, position);
        drawTextureRegionUnscaled(batch, graphics, rectangle, 0f);
    }

    public GridPoint2 getPosition() { return position; }
    public Rectangle getRectangle() { return rectangle; }

    public void dispose() {
        texture.dispose();
    }
}
