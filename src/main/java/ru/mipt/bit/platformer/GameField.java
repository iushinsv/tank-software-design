package ru.mipt.bit.platformer;

import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;
import ru.mipt.bit.platformer.util.TileMovement;

import java.util.List;

public class GameField {
    private TiledMapTileLayer tileLayer;
    private TileMovement tileMovement;

    public GameField(TiledMapTileLayer tileLayer, TileMovement tileMovement) {
        this.tileLayer = tileLayer;
        this.tileMovement = tileMovement;
    }

    public boolean canMove(GridPoint2 from, Direction direction, List<Obstacle> obstacles) {
        GridPoint2 to = direction.applyTo(from);
        for (Obstacle obstacle : obstacles) {
            if (obstacle.getPosition().equals(to)) {
                return false;
            }
        }
        // Можно добавить проверку границ поля, если нужно
        return true;
    }

    public void moveRectangleAtTileCenter(Rectangle rectangle, GridPoint2 tileCoordinates) {
        ru.mipt.bit.platformer.util.GdxGameUtils.moveRectangleAtTileCenter(tileLayer, rectangle, tileCoordinates);
    }

    public TileMovement getTileMovement() { return tileMovement; }
}
