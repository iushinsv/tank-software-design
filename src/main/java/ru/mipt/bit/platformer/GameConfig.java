package ru.mipt.bit.platformer;

import com.badlogic.gdx.math.GridPoint2;

public class GameConfig {
    // Tank configuration
    public static final GridPoint2 TANK_INITIAL_POSITION = new GridPoint2(1, 1);
    public static final Direction TANK_INITIAL_DIRECTION = Direction.RIGHT;
    public static final String TANK_TEXTURE_PATH = "images/tank_blue.png";

    // Obstacle configuration
    public static final GridPoint2 OBSTACLE_INITIAL_POSITION = new GridPoint2(1, 3);
    public static final String OBSTACLE_TEXTURE_PATH = "images/greenTree.png";

    // Movement configuration
    public static final float MOVEMENT_SPEED = 0.4f;

    // Level configuration
    public static final String LEVEL_FILE_PATH = "level.txt";

    // Bullet configuration
    public static final String BULLET_TEXTURE_PATH = "images/tank_blue.png"; // TODO: заменить на подходящую текстуру пули
    public static final int BULLET_DAMAGE = 25;
    public static final int BULLET_SIZE = 32;
}
