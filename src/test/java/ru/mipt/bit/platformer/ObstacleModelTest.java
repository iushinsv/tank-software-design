package ru.mipt.bit.platformer;

import com.badlogic.gdx.math.GridPoint2;
import org.junit.Test;
import static org.junit.Assert.*;

public class ObstacleModelTest {

    @Test
    public void testConstructor() {
        GridPoint2 pos = new GridPoint2(2, 3);
        ObstacleModel model = new ObstacleModel(pos);
        assertEquals(pos, model.getPosition());
    }
}
