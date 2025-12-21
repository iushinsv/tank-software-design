package ru.mipt.bit.platformer;

import com.badlogic.gdx.math.GridPoint2;

/**
 * Модель пули - содержит логику состояния пули.
 */
public class BulletModel {
    private GridPoint2 position;
    private final Direction direction;
    private boolean destroyed = false;

    public BulletModel(GridPoint2 position, Direction direction) {
        this.position = new GridPoint2(position);
        this.direction = direction;
    }

    public void move(GridPoint2 newPosition) {
        this.position.set(newPosition);
    }

    public GridPoint2 getPosition() {
        return position;
    }

    public Direction getDirection() {
        return direction;
    }

    public void destroy() {
        this.destroyed = true;
    }

    public boolean isDestroyed() {
        return destroyed;
    }
}
