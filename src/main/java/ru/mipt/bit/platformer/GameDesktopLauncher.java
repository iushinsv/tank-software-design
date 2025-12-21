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


public class GameDesktopLauncher implements ApplicationListener, GameLevel.LevelListener {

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
    private LevelGenerator levelGenerator;

    private Tank playerTank;
    private List<AITank> aiTanks;

    // Новый уровень с паттерном Наблюдатель
    private BasicGameLevel gameLevel;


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

        // Инициализируем renderables
        renderables = new ArrayList<>();

        // Создаем уровень
        gameLevel = new BasicGameLevel();
        gameLevel.addListener(this); // Подписываемся на изменения уровня

        // Создаем танк игрока
        TankModel playerModel = new TankModel(levelData.playerTankPosition, GameConfig.TANK_INITIAL_DIRECTION);
        TankView playerView = new TankView(GameConfig.TANK_TEXTURE_PATH);
        playerTank = new Tank(playerModel, playerView);
        gameLevel.addObject(playerTank);

        // Сохраняем AI танки
        aiTanks = levelData.aiTanks;
        for (AITank aiTank : aiTanks) {
            aiTank.setLevel(gameLevel);
            gameLevel.addObject(aiTank);
        }

        gameField = new GameField(groundLayer, tileMovement);
        playerDestinationCoordinates = new GridPoint2(levelData.playerTankPosition);

        // Добавляем препятствия в уровень
        for (Obstacle obstacle : levelData.obstacles) {
            gameLevel.addObject(obstacle);
        }

        // Инициализируем renderables из уровня
        renderables = new ArrayList<>(gameLevel.getObjects().stream()
            .filter(obj -> obj instanceof Renderable)
            .map(obj -> (Renderable) obj)
            .toList());
    }



    @Override
    public void render() {
        // get time passed since the last render
        float deltaTime = Gdx.graphics.getDeltaTime();

        // Шаг 1: Создание команд
        List<Command> commands = new ArrayList<>();

        // Команда движения игрока
        Direction movementDirection = inputHandler.processMovementInput(playerMovementProgress);
        if (movementDirection != null) {
            Command movementCommand = createMovementCommand(movementDirection);
            commands.add(movementCommand);
        }

        // Команда действия игрока (стрельба)
        Command actionCommand = inputHandler.processActionInput();
        if (actionCommand != null) {
            // Передаем уровень для стрельбы
            if (actionCommand instanceof ShootCommand) {
                ((ShootCommand) actionCommand).setLevel(gameLevel);
            }
            commands.add(actionCommand);
        }

        // Специальные команды
        inputHandler.processSpecialCommands();

        // Шаг 2: Выполнение команд
        for (Command command : commands) {
            command.execute(playerTank, gameField, getAllObstacles());
        }

        // Шаг 3: Обновление уровня (tick всех объектов)
        gameLevel.update(deltaTime);
        gameLevel.checkCollisions();

        // Шаг 4: Отрисовка
        renderGame(deltaTime);
    }

    private void renderGame(float deltaTime) {
        // clear the screen
        Gdx.gl.glClearColor(0f, 0f, 0.2f, 1f);
        Gdx.gl.glClear(GL_COLOR_BUFFER_BIT);

        // render each tile of the level
        levelRenderer.render();

        // start recording all drawing commands
        batch.begin();

        // Проверяем, нужно ли отображать полоски здоровья
        boolean showHealthBars = inputHandler.getToggleHealthCommand().isHealthBarsVisible();

        for (Renderable renderable : renderables) {
            if (renderable instanceof Tank tank && tank == playerTank) {
                // Игрок рендерится с анимацией
                if (showHealthBars && tank instanceof HasHealth) {
                    // Рендерим здоровье отдельно
                    tank.renderAnimated(batch, getSingleLayer(level), tileMovement, playerDestinationCoordinates, playerMovementProgress);
                    new HealthBarDecorator(tank, (HasHealth) tank).render(batch, getSingleLayer(level));
                } else {
                    tank.renderAnimated(batch, getSingleLayer(level), tileMovement, playerDestinationCoordinates, playerMovementProgress);
                }
            } else if (renderable instanceof AITank aiTank) {
                // AI танки рендерится с анимацией движения
                if (aiTank.isMoving() && aiTank.getDestination() != null) {
                    // Создаем временный GridPoint2 для анимации
                    aiTank.renderAnimated(batch, getSingleLayer(level), tileMovement,
                        new GridPoint2(aiTank.getDestination()), 1f - aiTank.getMovementProgress());
                } else {
                    // AI танк стоит на месте
                    aiTank.render(batch, getSingleLayer(level));
                }

                if (showHealthBars && aiTank instanceof HasHealth) {
                    new HealthBarDecorator(aiTank, (HasHealth) aiTank).render(batch, getSingleLayer(level));
                }
            } else {
                // Остальные объекты рендерится обычным способом
                renderable.render(batch, getSingleLayer(level));
            }
        }

        // submit all drawing requests
        batch.end();
    }

    private List<MovableObject> getAllObstacles() {
        return renderables.stream()
            .filter(r -> r instanceof MovableObject)
            .map(r -> (MovableObject) r)
            .collect(Collectors.toList());
    }

    private Command createMovementCommand(Direction direction) {
        return switch (direction) {
            case UP -> new MoveUpCommand();
            case DOWN -> new MoveDownCommand();
            case LEFT -> new MoveLeftCommand();
            case RIGHT -> new MoveRightCommand();
        };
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




    // LevelListener methods
    @Override
    public void onObjectAdded(GameObject object) {
        if (object instanceof Renderable) {
            renderables.add((Renderable) object);
        }
    }

    @Override
    public void onObjectRemoved(GameObject object) {
        if (object instanceof Renderable) {
            renderables.remove((Renderable) object);
        }
        // Также убираем из списков AI танков если нужно
        if (object instanceof AITank) {
            aiTanks.remove((AITank) object);
        }
    }

    public static void main(String[] args) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        // level width: 10 tiles x 128px, height: 8 tiles x 128px
        config.setWindowedMode(1280, 1024);
        new Lwjgl3Application(new GameDesktopLauncher(), config);
    }
}
