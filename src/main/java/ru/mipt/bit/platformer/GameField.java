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

    public boolean canMove(GridPoint2 from, Direction direction, List<? extends MovableObject> obstacles) {
        GridPoint2 to = direction.applyTo(from);
        
        // Проверяем границы уровня
        if (to.x < 0 || to.x >= tileLayer.getWidth() || to.y < 0 || to.y >= tileLayer.getHeight()) {
            return false;
        }
        
        // Проверяем препятствия
        for (MovableObject obstacle : obstacles) {
            if (obstacle.getPosition().equals(to)) {
                return false;
            }
        }
        
        return true;
    }



    public void moveRectangleAtTileCenter(Rectangle rectangle, GridPoint2 tileCoordinates) {
        ru.mipt.bit.platformer.util.GdxGameUtils.moveRectangleAtTileCenter(tileLayer, rectangle, tileCoordinates);
    }

    public TileMovement getTileMovement() { return tileMovement; }
}
