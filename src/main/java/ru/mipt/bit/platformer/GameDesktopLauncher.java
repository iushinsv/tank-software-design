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
    
    private Tank playerTank;
    private List<AITank> aiTanks;


   @Override
    public void create() {
        batch = new SpriteBatch();
        inputHandler = new InputHandler(new KeyboardInputScheme());

        // load level tiles
        level = new TmxMapLoader().load("level.tmx");
        levelRenderer = createSingleLayerMapRenderer(level, batch);
        TiledMapTileLayer groundLayer = getSingleLayer(level);
        tileMovement = new TileMovement(groundLayer, Interpolation.smooth);

        // Выбираем тип генератора (пока hardcoded - можно сделать через аргументы командной строки позже)
        levelGenerator = new RandomLevelGenerator();
        
        // Генерируем уровень
        LevelGenerator.LevelData levelData = levelGenerator.generate();
        
        // Создаем танк игрока
        TankModel playerModel = new TankModel(levelData.playerTankPosition, GameConfig.TANK_INITIAL_DIRECTION);
        TankView playerView = new TankView(GameConfig.TANK_TEXTURE_PATH);
        playerTank = new Tank(playerModel, playerView);
        
        // Сохраняем AI танки
        aiTanks = levelData.aiTanks;

        gameField = new GameField(groundLayer, tileMovement);
        playerDestinationCoordinates = new GridPoint2(levelData.playerTankPosition);

        // Создаем список рендеринга: игрок + AI танки + препятствия
        renderables = new ArrayList<>();
        renderables.add(playerTank);
        renderables.addAll(aiTanks);
        renderables.addAll(levelData.obstacles);
    }



    @Override
    public void render() {
        // clear the screen
        Gdx.gl.glClearColor(0f, 0f, 0.2f, 1f);
        Gdx.gl.glClear(GL_COLOR_BUFFER_BIT);

        // get time passed since the last render
        float deltaTime = Gdx.graphics.getDeltaTime();

        // Обрабатываем специальные команды (клавиша L для здоровья)
        inputHandler.processSpecialCommands();

        // Обновляем AI танки
        // Получаем все препятствия из renderables
        List<MovableObject> allObstacles = renderables.stream()
            .filter(r -> r instanceof Obstacle)
            .map(r -> (Obstacle) r)
            .collect(Collectors.toList());
        
        for (AITank aiTank : aiTanks) {
            aiTank.update(deltaTime, gameField, allObstacles, aiTanks);
        }

        // Управление игроком
        Direction newDirection = inputHandler.processMovementInput(playerMovementProgress);
        // Получаем все препятствия + AI танки для проверки коллизий
        List<MovableObject> obstaclesForPlayer = new ArrayList<>(allObstacles);

        for (AITank aiTank : aiTanks) {
            obstaclesForPlayer.add(aiTank);
        }
        
        if (newDirection != null && gameField.canMove(playerTank.getPosition(), newDirection, obstaclesForPlayer)) {
            playerTank.rotate(newDirection);
            playerDestinationCoordinates.set(newDirection.applyTo(playerTank.getPosition()));
            playerMovementProgress = 0f;
        }

        // playerMovementProgress = continueProgress(playerMovementProgress, deltaTime, MOVEMENT_SPEED);
        playerMovementProgress = continueProgress(playerMovementProgress, deltaTime, GameConfig.MOVEMENT_SPEED);

        if (isEqual(playerMovementProgress, 1f)) {
            // record that the player has reached his/her destination
            playerTank.move(playerDestinationCoordinates);
        }

        // render each tile of the level
        levelRenderer.render();

        // start recording all drawing commands
        batch.begin();

        // Проверяем, нужно ли отображать полоски здоровья
        boolean showHealthBars = inputHandler.getToggleHealthCommand().isHealthBarsVisible();
        if (showHealthBars) {
            System.out.println("Health bars should be visible");
        }

        for (Renderable renderable : renderables) {
            if (renderable instanceof Tank tank && tank == playerTank) {
                // Игрок рендерится с анимацией
                Renderable playerToRender = ((AnimatedRenderable) tank);
                if (showHealthBars && tank instanceof HasHealth) {
                    playerToRender = new HealthBarDecorator(playerToRender, (HasHealth) tank);
                }
                ((AnimatedRenderable) playerToRender).renderAnimated(batch, getSingleLayer(level), tileMovement, playerDestinationCoordinates, playerMovementProgress);
            } else if (renderable instanceof AITank aiTank) {
                // AI танки рендерится с анимацией движения
                Renderable aiToRender = aiTank;
                if (showHealthBars && aiTank instanceof HasHealth) {
                    aiToRender = new HealthBarDecorator(aiToRender, (HasHealth) aiTank);
                }

                if (aiTank.isMoving() && aiTank.getDestination() != null) {
                    // Создаем временный GridPoint2 для анимации
                    ((AnimatedRenderable) aiToRender).renderAnimated(batch, getSingleLayer(level), tileMovement,
                        new GridPoint2(aiTank.getDestination()), 1f - aiTank.getMovementProgress());
                } else {
                    // AI танк стоит на месте
                    aiToRender.render(batch, getSingleLayer(level));
                }
            } else {
                // Препятствия рендерится обычным способом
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
        playerTank.dispose();
        // Dispose AI танков
        for (AITank aiTank : aiTanks) {
            aiTank.dispose();
        }
        // Dispose препятствий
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
