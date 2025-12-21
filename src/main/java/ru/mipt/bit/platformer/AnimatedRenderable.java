package ru.mipt.bit.platformer;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.GridPoint2;

import ru.mipt.bit.platformer.util.TileMovement;

public interface AnimatedRenderable extends Renderable {
    void renderAnimated(Batch batch, TiledMapTileLayer tileLayer, TileMovement tileMovement, GridPoint2 destination, float progress);
}
