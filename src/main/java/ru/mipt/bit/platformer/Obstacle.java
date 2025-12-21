package ru.mipt.bit.platformer;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;

import static ru.mipt.bit.platformer.util.GdxGameUtils.*;

public class Obstacle implements GameObject, MovableObject {
    private ObstacleModel model;
    private ObstacleView view;

    public Obstacle(ObstacleModel model, ObstacleView view) {
        this.model = model;
        this.view = view;
    }

    public void render(Batch batch, TiledMapTileLayer tileLayer) {
        moveRectangleAtTileCenter(tileLayer, view.getRectangle(), model.getPosition());
        view.render(batch, view.getRectangle());
    }

    @Override
    public void update(float deltaTime) {
        // Препятствия не обновляются
    }

    @Override
    public boolean shouldBeRemoved() {
        return false; // Препятствия не удаляются
    }

    public GridPoint2 getPosition() { return model.getPosition(); }
    public Rectangle getRectangle() { return view.getRectangle(); }

    public void dispose() {
        view.dispose();
    }
}
