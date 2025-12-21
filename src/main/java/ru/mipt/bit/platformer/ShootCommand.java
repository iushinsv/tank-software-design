package ru.mipt.bit.platformer;

/**
 * Команда стрельбы.
 */
public class ShootCommand implements Command {

    private GameLevel level;

    public ShootCommand() {
        this.level = null; // Для AI танков уровень передается отдельно
    }

    public ShootCommand(GameLevel level) {
        this.level = level;
    }

    public void setLevel(GameLevel level) {
        this.level = level;
    }

    @Override
    public boolean execute(Tank tank, GameField gameField, java.util.List<MovableObject> obstacles) {
        // Стрельба всегда возможна, если танк жив
        if (tank instanceof HasHealth && ((HasHealth) tank).isAlive()) {
            tank.shoot(level);
            return true;
        }
        return false;
    }
}
