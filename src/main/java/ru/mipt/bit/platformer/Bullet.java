package ru.mipt.bit.platformer;

import com.badlogic.gdx.math.GridPoint2;

/**
 * Пуля - объект, который движется в заданном направлении и наносит урон при столкновении.
 */
public class Bullet implements GameObject, MovableObject, Renderable {
    private final BulletModel model;
    private final BulletView view;

    public Bullet(GridPoint2 position, Direction direction) {
        this.model = new BulletModel(position, direction);
        this.view = new BulletView(GameConfig.BULLET_TEXTURE_PATH);
    }

    // GameObject methods
    @Override
    public void update(float deltaTime) {
        live(deltaTime);
    }

    public void live(float deltaTime) {
        // Двигаемся в направлении
        GridPoint2 newPosition = model.getDirection().applyTo(model.getPosition());
        model.move(newPosition);
    }

    @Override
    public boolean shouldBeRemoved() {
        return model.isDestroyed();
    }

    public int getDamage() {
        return GameConfig.BULLET_DAMAGE;
    }

    @Override
    public GridPoint2 getPosition() {
        return model.getPosition();
    }

    @Override
    public void render(com.badlogic.gdx.graphics.g2d.Batch batch, com.badlogic.gdx.maps.tiled.TiledMapTileLayer tileLayer) {
        view.render(batch, model.getPosition(), tileLayer);
    }

    public void destroy() {
        model.destroy();
    }

    public Direction getDirection() {
        return model.getDirection();
    }

    public void dispose() {
        view.dispose();
    }
}
