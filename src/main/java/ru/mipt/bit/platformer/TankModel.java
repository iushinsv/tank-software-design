package ru.mipt.bit.platformer;

import com.badlogic.gdx.math.GridPoint2;
import java.util.Random;

public class TankModel implements HasHealth {
    private GridPoint2 position;
    private Direction direction;
    private int health;
    private final int maxHealth;
    private static final Random random = new Random();

    public TankModel(GridPoint2 initialPosition, Direction initialDirection) {
        this.position = new GridPoint2(initialPosition);
        this.direction = initialDirection;
        // Случайное здоровье от 80 до 100
        this.maxHealth = 80 + random.nextInt(21); // 80-100
        this.health = maxHealth;
    }

    public void move(GridPoint2 newPosition) {
        position.set(newPosition);
    }

    public void rotate(Direction newDirection) {
        direction = newDirection;
    }

    public GridPoint2 getPosition() { return position; }
    public Direction getDirection() { return direction; }

    @Override
    public int getHealth() {
        return health;
    }

    @Override
    public void setHealth(int health) {
        this.health = Math.max(0, Math.min(health, maxHealth));
    }

    @Override
    public int getMaxHealth() {
        return maxHealth;
    }
}
