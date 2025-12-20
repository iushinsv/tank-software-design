package ru.mipt.bit.platformer;

import com.badlogic.gdx.math.GridPoint2;

public class TankModel {
    private GridPoint2 position;
    private Direction direction;

    public TankModel(GridPoint2 initialPosition, Direction initialDirection) {
        this.position = new GridPoint2(initialPosition);
        this.direction = initialDirection;
    }

    public void move(GridPoint2 newPosition) {
        position.set(newPosition);
    }

    public void rotate(Direction newDirection) {
        direction = newDirection;
    }

    public GridPoint2 getPosition() { return position; }
    public Direction getDirection() { return direction; }
}
