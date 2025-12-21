package ru.mipt.bit.platformer;

import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.GridPoint2;
import org.junit.Test;
import java.util.List;

import static org.junit.Assert.*;

public class MoveUpCommandTest {

    @Test
    public void testCommandCreation() {
        MoveUpCommand command = new MoveUpCommand();
        assertNotNull("Command should be created", command);
    }
    
    @Test
    public void testCommandInterface() {
        MoveUpCommand command = new MoveUpCommand();
        assertTrue("Command should implement Command interface", command instanceof Command);
    }
}
