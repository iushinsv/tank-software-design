package ru.mipt.bit.platformer;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;

public interface Renderable {
    void render(Batch batch, TiledMapTileLayer tileLayer);
}
