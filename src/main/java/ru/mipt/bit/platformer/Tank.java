package ru.mipt.bit.platformer;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;

import static ru.mipt.bit.platformer.util.GdxGameUtils.*;

import ru.mipt.bit.platformer.util.TileMovement;

public class Tank implements AnimatedRenderable, GameObject, HasHealth {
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

    // GameObject methods
    @Override
    public void update(float deltaTime) {
        // Tank не обновляется автоматически, только по командам
    }

    @Override
    public boolean shouldBeRemoved() {
        return !isAlive();
    }

    // HasHealth methods (delegate to model)
    @Override
    public int getHealth() {
        return model.getHealth();
    }

    @Override
    public void setHealth(int health) {
        model.setHealth(health);
    }

    @Override
    public int getMaxHealth() {
        return model.getMaxHealth();
    }

    @Override
    public boolean isAlive() {
        return model.isAlive();
    }

    /**
     * Стреляет пулей в направлении танка.
     * @param level уровень для регистрации пули
     */
    public void shoot(GameLevel level) {
        GridPoint2 bulletPosition = model.getDirection().applyTo(model.getPosition());
        System.out.println("Tank.shoot: Creating bullet at " + bulletPosition + " direction " + model.getDirection());
        Bullet bullet = new Bullet(bulletPosition, model.getDirection());
        System.out.println("Tank.shoot: Adding bullet to level");
        level.addObject(bullet);
        System.out.println("Tank.shoot: Bullet added, level now has " + level.getObjects().size() + " objects");
    }

    public void dispose() {
        view.dispose();
    }
}
