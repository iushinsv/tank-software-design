package ru.mipt.bit.platformer;

import com.badlogic.gdx.math.GridPoint2;
import org.junit.Test;
import static org.junit.Assert.*;

public class TankModelTest {

    @Test
    public void testConstructor() {
        GridPoint2 pos = new GridPoint2(1, 2);
        TankModel model = new TankModel(pos, Direction.RIGHT);
        assertEquals(pos, model.getPosition());
        assertEquals(Direction.RIGHT, model.getDirection());
    }

    @Test
    public void testMove() {
        TankModel model = new TankModel(new GridPoint2(0, 0), Direction.UP);
        GridPoint2 newPos = new GridPoint2(1, 1);
        model.move(newPos);
        assertEquals(newPos, model.getPosition());
    }

    @Test
    public void testRotate() {
        TankModel model = new TankModel(new GridPoint2(0, 0), Direction.UP);
        model.rotate(Direction.LEFT);
        assertEquals(Direction.LEFT, model.getDirection());
    }
}
