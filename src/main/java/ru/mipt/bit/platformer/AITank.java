package ru.mipt.bit.platformer;

import com.badlogic.gdx.math.GridPoint2;
import java.util.List;
import java.util.Random;

/**
 * AI-управляемый танк с случайным движением.
 */
public class AITank extends Tank implements MovableObject {

    
    private static final Random random = new Random();
    private Command[] commands;
    private float movementProgress = 1f;
    private GridPoint2 destination = null;
    private float thinkTimer = 0f; // Таймер "размышлений" между движениями
    private static final float THINK_TIME = 2.0f; // Время ожидания между движениями в секундах
    
    public AITank(TankModel model, TankView view) {
        super(model, view);

        // Инициализируем массив команд для всех направлений
        commands = new Command[] {
            new MoveUpCommand(),
            new MoveDownCommand(),
            new MoveLeftCommand(),
            new MoveRightCommand()
        };
    }

    private GameLevel level; // Для стрельбы

    /**
     * Установить уровень для регистрации пуль.
     */
    public void setLevel(GameLevel level) {
        this.level = level;
    }
    
    /**
     * Обновить AI логику танка.
     * @param deltaTime время с прошлого кадра
     * @param gameField игровое поле
     * @param obstacles список препятствий
     * @param allTanks список всех танков для проверки коллизий
     * @param level уровень для регистрации пуль
     */
    public void update(float deltaTime, GameField gameField, List<MovableObject> obstacles, List<AITank> allTanks, GameLevel level) {
        // Если танк не движется, проверяем таймер размышлений
        if (movementProgress >= 1f) {
            thinkTimer -= deltaTime;

            // Если таймер истек, пытаемся выполнить команду
            if (thinkTimer <= 0f) {
                boolean commandExecuted = executeRandomCommand(gameField, obstacles, allTanks);
                if (commandExecuted) {
                    movementProgress = 0f; // Начинаем движение только если команда выполнена
                    thinkTimer = THINK_TIME; // Сбрасываем таймер после движения
                } else {
                    // Если не смогли двигаться, подождем еще немного
                    thinkTimer = 0.5f; // Короткая пауза перед следующей попыткой
                }
            }
        } else {
            // Продолжаем движение
            movementProgress = continueProgress(movementProgress, deltaTime, GameConfig.MOVEMENT_SPEED);

            if (movementProgress >= 1f && destination != null) {
                // Движение завершено
                move(destination);
                destination = null;
                thinkTimer = THINK_TIME; // Начинаем отсчет времени ожидания
            }
        }
    }
    
    /**
     * Выполнить случайную команду движения.
     * @return true если команда выполнена успешно
     */
    private boolean executeRandomCommand(GameField gameField, List<MovableObject> obstacles, List<AITank> allTanks) {
        // Создаем список всех препятствий включая другие танки
        List<MovableObject> allObstacles = new java.util.ArrayList<>(obstacles);
        for (AITank tank : allTanks) {
            if (tank != this) {
                allObstacles.add(tank);
            }
        }

        // Случайная стрельба (низкая вероятность)
        if (Math.random() < 0.10 && level != null) { // 2% шанс стрелять
            new ShootCommand(level).execute(this, gameField, allObstacles);
            return true; // Стрельба всегда "успешна"
        }

        // Пытаемся выполнить случайную команду движения с повышенной вероятностью
        if (Math.random() < 0.1) { // 10% шанс двигаться каждый кадр = ~6 движений в секунду
            int attempts = 10; // Максимум 10 попыток найти валидное направление
            for (int i = 0; i < attempts; i++) {
                Command command = commands[(int)(Math.random() * commands.length)];
                if (command.execute(this, gameField, allObstacles)) {
                    // Команда выполнена успешно, устанавливаем destination
                    destination = getDirection().applyTo(getPosition());
                    return true;
                }
            }
        }
        return false; // Команда не выполнена
    }
    
    /**
     * Проверить, движется ли танк в данный момент.
     */
    public boolean isMoving() {
        return movementProgress < 1f;
    }
    
    /**
     * Получить позицию назначения (куда движется танк).
     */
    public GridPoint2 getDestination() {
        return destination;
    }

    /**
     * Получить прогресс движения (0-1).
     */
    public float getMovementProgress() {
        return movementProgress;
    }
    
    private float continueProgress(float previousProgress, float deltaTime, float speed) {
        return Math.min(previousProgress + deltaTime / speed, 1f);
    }
}
