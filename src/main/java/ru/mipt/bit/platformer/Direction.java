package ru.mipt.bit.platformer;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Vector2;

public enum Direction {
    UP(90f, new Vector2(0, 1)),
    DOWN(-90f, new Vector2(0, -1)),
    LEFT(-180f, new Vector2(-1, 0)),
    RIGHT(0f, new Vector2(1, 0));

    private final float rotation;
    private final Vector2 directionVector;

    Direction(float rotation, Vector2 directionVector) {
        this.rotation = rotation;
        this.directionVector = directionVector;
    }

    public float getRotation() { return rotation; }
    public Vector2 getDirectionVector() { return directionVector; }

    public GridPoint2 applyTo(GridPoint2 point) {
        return new GridPoint2(point.x + (int)directionVector.x, point.y + (int)directionVector.y);
    }
}
