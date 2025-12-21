package ru.mipt.bit.platformer;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.MapRenderer;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.math.Rectangle;
import ru.mipt.bit.platformer.util.TileMovement;

// import static com.badlogic.gdx.Input.Keys.*;
import static com.badlogic.gdx.graphics.GL20.GL_COLOR_BUFFER_BIT;
import static com.badlogic.gdx.math.MathUtils.isEqual;
import static ru.mipt.bit.platformer.util.GdxGameUtils.*;

import com.badlogic.gdx.Input.Keys;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;  

import java.util.ArrayList;  


public class GameDesktopLauncher implements ApplicationListener {

    // private static final float MOVEMENT_SPEED = 0.4f;
    // MOVEMENT_SPEED теперь берется из GameConfig.MOVEMENT_SPEED

    private Batch batch;

    private TiledMap level;
    private MapRenderer levelRenderer;
    private TileMovement tileMovement;

    private Tank tank;
    private Obstacle obstacle;
    private GameField gameField;
    private GridPoint2 playerDestinationCoordinates;
    private float playerMovementProgress = 1f;

    private InputHandler inputHandler;
    private List<Renderable> renderables;
    private LevelGenerator levelGenerator;  // <-- ДОБАВИТЬ ЭТУ СТРОКУ


    @Override
    public void create() {
        batch = new SpriteBatch();
        // inputHandler = new InputHandler();
        inputHandler = new InputHandler(new KeyboardInputScheme());


        // load level tiles
        level = new TmxMapLoader().load("level.tmx");
        levelRenderer = createSingleLayerMapRenderer(level, batch);
        TiledMapTileLayer groundLayer = getSingleLayer(level);
        tileMovement = new TileMovement(groundLayer, Interpolation.smooth);

        // TankModel tankModel = new TankModel(new GridPoint2(1, 1), Direction.RIGHT);
        // TankView tankView = new TankView("images/tank_blue.png");
        // TankModel tankModel = new TankModel(GameConfig.TANK_INITIAL_POSITION, GameConfig.TANK_INITIAL_DIRECTION);
        // TankView tankView = new TankView(GameConfig.TANK_TEXTURE_PATH);
        // tank = new Tank(tankModel, tankView);

        // // ObstacleModel obstacleModel = new ObstacleModel(new GridPoint2(1, 3));
        // // ObstacleView obstacleView = new ObstacleView("images/greenTree.png");
        // ObstacleModel obstacleModel = new ObstacleModel(GameConfig.OBSTACLE_INITIAL_POSITION);
        // ObstacleView obstacleView = new ObstacleView(GameConfig.OBSTACLE_TEXTURE_PATH);
        // obstacle = new Obstacle(obstacleModel, obstacleView);

        // gameField = new GameField(groundLayer, tileMovement);
        // // playerDestinationCoordinates = new GridPoint2(1, 1);
        // playerDestinationCoordinates = new GridPoint2(GameConfig.TANK_INITIAL_POSITION);

        // // Create renderables list after objects are initialized
        // // List<Renderable> renderables = List.of(tank, obstacle);
        // renderables = List.of(tank, obstacle);
                // Выбираем тип генератора (пока hardcoded - можно сделать через аргументы командной строки позже)
        
        levelGenerator = new RandomLevelGenerator();  // Или new FileLevelGenerator(GameConfig.LEVEL_FILE_PATH);
        
        // Генерируем уровень
        LevelGenerator.LevelData levelData = levelGenerator.generate();
        
        // Создаем танк с позицией из генератора
        TankModel tankModel = new TankModel(levelData.tankPosition, GameConfig.TANK_INITIAL_DIRECTION);
        TankView tankView = new TankView(GameConfig.TANK_TEXTURE_PATH);
        tank = new Tank(tankModel, tankView);

        gameField = new GameField(groundLayer, tileMovement);
        playerDestinationCoordinates = new GridPoint2(levelData.tankPosition);

        // Создаем список рендеринга: танк + все препятствия
        renderables = new ArrayList<>();
        renderables.add(tank);
        renderables.addAll(levelData.obstacles);

    }


    @Override
    public void render() {
        // clear the screen
        Gdx.gl.glClearColor(0f, 0f, 0.2f, 1f);
        Gdx.gl.glClear(GL_COLOR_BUFFER_BIT);

        // get time passed since the last render
        float deltaTime = Gdx.graphics.getDeltaTime();

        Direction newDirection = inputHandler.processMovementInput(playerMovementProgress);
        // Получаем все препятствия кроме танка из renderables
        List<MovableObject> obstacles = renderables.stream()
            .filter(r -> r instanceof Obstacle)
            .map(r -> (Obstacle) r)
            .collect(java.util.stream.Collectors.toList());
        if (newDirection != null && gameField.canMove(tank.getPosition(), newDirection, obstacles)) {
            tank.rotate(newDirection);
            playerDestinationCoordinates.set(newDirection.applyTo(tank.getPosition()));
            playerMovementProgress = 0f;
        }

        // // calculate interpolated player screen coordinates
        // tileMovement.moveRectangleBetweenTileCenters(tank.getRectangle(), tank.getPosition(), playerDestinationCoordinates, playerMovementProgress);

        // playerMovementProgress = continueProgress(playerMovementProgress, deltaTime, MOVEMENT_SPEED);
        playerMovementProgress = continueProgress(playerMovementProgress, deltaTime, GameConfig.MOVEMENT_SPEED);

        if (isEqual(playerMovementProgress, 1f)) {
            // record that the player has reached his/her destination
            tank.move(playerDestinationCoordinates);
        }

        // render each tile of the level
        levelRenderer.render();

        // start recording all drawing commands
        batch.begin();

        for (Renderable renderable : renderables) {
            if (renderable instanceof AnimatedRenderable animated) {
                animated.renderAnimated(batch, getSingleLayer(level), tileMovement, playerDestinationCoordinates, playerMovementProgress);
            } else {
                renderable.render(batch, getSingleLayer(level));
            }
        }


        // submit all drawing requests
        batch.end();
    }


    @Override
    public void resize(int width, int height) {
        // do not react to window resizing
    }

    @Override
    public void pause() {
        // game doesn't get paused
    }

    @Override
    public void resume() {
        // game doesn't get paused
    }

    @Override
    public void dispose() {
        tank.dispose();
        // Dispose всех препятствий
        for (Renderable renderable : renderables) {
            if (renderable instanceof Obstacle obstacle) {
                obstacle.dispose();
            }
        }
        level.dispose();
        batch.dispose();
    }



    public static void main(String[] args) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        // level width: 10 tiles x 128px, height: 8 tiles x 128px
        config.setWindowedMode(1280, 1024);
        new Lwjgl3Application(new GameDesktopLauncher(), config);
    }
}
