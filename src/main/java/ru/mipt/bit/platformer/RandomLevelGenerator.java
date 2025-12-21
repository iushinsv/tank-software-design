package ru.mipt.bit.platformer;

import com.badlogic.gdx.math.GridPoint2;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.HashSet;

/**
 * Генератор уровней со случайными препятствиями и позицией игрока.
 */
public class RandomLevelGenerator implements LevelGenerator {
    
    private static final int MIN_OBSTACLES = 5;
    private static final int MAX_OBSTACLES = 15;
    private static final int LEVEL_WIDTH = 10;
    private static final int LEVEL_HEIGHT = 8;
    
    private final Random random = new Random();
    
    @Override
    public LevelData generate() {
        Set<GridPoint2> occupiedPositions = new HashSet<>();
        List<Obstacle> obstacles = new ArrayList<>();
        
        // Генерируем случайное количество препятствий
        int obstacleCount = random.nextInt(MAX_OBSTACLES - MIN_OBSTACLES + 1) + MIN_OBSTACLES;
        
        // Создаем препятствия
        for (int i = 0; i < obstacleCount; i++) {
            GridPoint2 position = generateUniquePosition(occupiedPositions);
            occupiedPositions.add(position);
            
            ObstacleModel obstacleModel = new ObstacleModel(position);
            ObstacleView obstacleView = new ObstacleView(GameConfig.OBSTACLE_TEXTURE_PATH);
            Obstacle obstacle = new Obstacle(obstacleModel, obstacleView);
            obstacles.add(obstacle);
        }
        
        // Генерируем позицию танка (не на препятствии)
        GridPoint2 tankPosition = generateUniquePosition(occupiedPositions);
        
        return new LevelData(obstacles, tankPosition);
    }
    
    /**
     * Генерирует уникальную позицию, не занятую другими объектами.
     */
    private GridPoint2 generateUniquePosition(Set<GridPoint2> occupiedPositions) {
        GridPoint2 position;
        do {
            int x = random.nextInt(LEVEL_WIDTH);
            int y = random.nextInt(LEVEL_HEIGHT);
            position = new GridPoint2(x, y);
        } while (occupiedPositions.contains(position));
        
        return position;
    }
}
