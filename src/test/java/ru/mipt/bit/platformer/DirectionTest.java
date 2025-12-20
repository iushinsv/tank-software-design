package ru.mipt.bit.platformer;

import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Vector2;
import org.junit.Test;
import static org.junit.Assert.*;

public class DirectionTest {

    @Test
    public void testGetRotation() {
        assertEquals(90f, Direction.UP.getRotation(), 0.01f);
        assertEquals(-90f, Direction.DOWN.getRotation(), 0.01f);
        assertEquals(-180f, Direction.LEFT.getRotation(), 0.01f);
        assertEquals(0f, Direction.RIGHT.getRotation(), 0.01f);
    }

    @Test
    public void testGetDirectionVector() {
        assertEquals(new Vector2(0, 1), Direction.UP.getDirectionVector());
        assertEquals(new Vector2(0, -1), Direction.DOWN.getDirectionVector());
        assertEquals(new Vector2(-1, 0), Direction.LEFT.getDirectionVector());
        assertEquals(new Vector2(1, 0), Direction.RIGHT.getDirectionVector());
    }

    @Test
    public void testApplyTo() {
        GridPoint2 point = new GridPoint2(1, 1);
        assertEquals(new GridPoint2(1, 2), Direction.UP.applyTo(point));
        assertEquals(new GridPoint2(1, 0), Direction.DOWN.applyTo(point));
        assertEquals(new GridPoint2(0, 1), Direction.LEFT.applyTo(point));
        assertEquals(new GridPoint2(2, 1), Direction.RIGHT.applyTo(point));
    }
}
