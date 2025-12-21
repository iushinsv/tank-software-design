package ru.mipt.bit.platformer;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;
import ru.mipt.bit.platformer.util.GdxGameUtils;

/**
 * Представление пули - отвечает за рендеринг.
 */
public class BulletView {
    private Texture texture;
    private Rectangle rectangle;

    public BulletView(String texturePath) {
        this.texture = new Texture(texturePath);
        this.rectangle = new Rectangle(0, 0, GameConfig.BULLET_SIZE, GameConfig.BULLET_SIZE);
    }

    public void render(Batch batch, GridPoint2 position, TiledMapTileLayer tileLayer) {
        // Вычисляем центр тайла
        var tileCenter = GdxGameUtils.calculateTileCenter(tileLayer, position);
        rectangle.setCenter(tileCenter.x, tileCenter.y);

        batch.draw(texture, rectangle.x, rectangle.y, rectangle.width, rectangle.height);
    }

    public Rectangle getRectangle() {
        return rectangle;
    }

    public void dispose() {
        texture.dispose();
    }
}
