package ru.mipt.bit.platformer;
import com.badlogic.gdx.math.GridPoint2;

public enum Direction {
    UP(90f, 0, 1),
    DOWN(-90f, 0, -1),
    LEFT(-180f, -1, 0),
    RIGHT(0f, 1, 0);

    private final float rotation;
    private final int deltaX;
    private final int deltaY;

    Direction(float rotation, int deltaX, int deltaY) {
        this.rotation = rotation;
        this.deltaX = deltaX;
        this.deltaY = deltaY;
    }

    public float getRotation() { return rotation; }
    public int getDeltaX() { return deltaX; }
    public int getDeltaY() { return deltaY; }

    public GridPoint2 applyTo(GridPoint2 point) {
        return new GridPoint2(point.x + deltaX, point.y + deltaY);
    }
}
