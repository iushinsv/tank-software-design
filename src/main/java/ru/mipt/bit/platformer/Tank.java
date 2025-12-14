package ru.mipt.bit.platformer;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;

import static ru.mipt.bit.platformer.util.GdxGameUtils.*;

public class Tank {
    private GridPoint2 position;
    private Direction direction;
    private Texture texture;
    private TextureRegion graphics;
    private Rectangle rectangle;

    public Tank(GridPoint2 initialPosition, Direction initialDirection, String texturePath) {
        this.position = new GridPoint2(initialPosition);
        this.direction = initialDirection;
        this.texture = new Texture(texturePath);
        this.graphics = new TextureRegion(texture);
        this.rectangle = createBoundingRectangle(graphics);
    }

    public void move(GridPoint2 newPosition) {
        position.set(newPosition);
    }

    public void rotate(Direction newDirection) {
        direction = newDirection;
    }

    public void render(Batch batch, TiledMapTileLayer tileLayer) {
        drawTextureRegionUnscaled(batch, graphics, rectangle, direction.getRotation());
    }

    public GridPoint2 getPosition() { return position; }
    public Direction getDirection() { return direction; }
    public Rectangle getRectangle() { return rectangle; }

    public void dispose() {
        texture.dispose();
    }
}
