package ru.mipt.bit.platformer;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;

import static ru.mipt.bit.platformer.util.GdxGameUtils.*;

import ru.mipt.bit.platformer.util.TileMovement;

public class Tank implements AnimatedRenderable {
    private TankModel model;
    private TankView view;

    public Tank(TankModel model, TankView view) {
        this.model = model;
        this.view = view;
    }

    public void move(GridPoint2 newPosition) {
        model.move(newPosition);
    }

    public void rotate(Direction newDirection) {
        model.rotate(newDirection);
    }

    @Override
    public void render(Batch batch, TiledMapTileLayer tileLayer) {
        moveRectangleAtTileCenter(tileLayer, view.getRectangle(), model.getPosition());
        view.render(batch, view.getRectangle(), model.getDirection());
    }

    @Override
    public void renderAnimated(Batch batch, TiledMapTileLayer tileLayer, TileMovement tileMovement, GridPoint2 destination, float progress) {
        if (progress >= 1f) {
            moveRectangleAtTileCenter(tileLayer, view.getRectangle(), model.getPosition());
        } else {
            tileMovement.moveRectangleBetweenTileCenters(view.getRectangle(), model.getPosition(), destination, progress);
        }
        view.render(batch, view.getRectangle(), model.getDirection());
    }
    

    public GridPoint2 getPosition() { return model.getPosition(); }
    public Direction getDirection() { return model.getDirection(); }
    public Rectangle getRectangle() { return view.getRectangle(); }

    public void dispose() {
        view.dispose();
    }
}
