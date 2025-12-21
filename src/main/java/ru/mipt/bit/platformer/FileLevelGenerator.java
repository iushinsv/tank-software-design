package ru.mipt.bit.platformer;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.math.GridPoint2;
import java.util.ArrayList;
import java.util.List;

/**
 * Генератор уровней из текстового файла.
 * Формат файла:
 * T - дерево (препятствие)
 * X - начальная позиция танка
 * _ - пустая клетка
 */
public class FileLevelGenerator implements LevelGenerator {
    
    private final String levelFilePath;
    
    public FileLevelGenerator(String levelFilePath) {
        this.levelFilePath = levelFilePath;
    }
    
    @Override
    public LevelData generate() {
        FileHandle file = Gdx.files.internal(levelFilePath);
        if (!file.exists()) {
            throw new IllegalArgumentException("Level file not found: " + levelFilePath);
        }
        
        String content = file.readString();
        String[] lines = content.trim().split("\\r?\\n");
        
        // Определяем размеры уровня
        int height = lines.length;
        int width = height > 0 ? lines[0].length() : 0;
        
        List<Obstacle> obstacles = new ArrayList<>();
        GridPoint2 playerTankPosition = null;
        
        // Парсим каждую строку
        for (int y = 0; y < height; y++) {
            String line = lines[y];
            if (line.length() != width) {
                throw new IllegalArgumentException("Inconsistent line length in level file at line " + (y + 1));
            }
            
            for (int x = 0; x < width; x++) {
                char symbol = line.charAt(x);
                GridPoint2 position = new GridPoint2(x, height - 1 - y); // Инвертируем Y, так как файл читается сверху вниз
                
                switch (symbol) {
                    case 'T':
                        // Создаем препятствие
                        ObstacleModel obstacleModel = new ObstacleModel(position);
                        ObstacleView obstacleView = new ObstacleView(GameConfig.OBSTACLE_TEXTURE_PATH);
                        Obstacle obstacle = new Obstacle(obstacleModel, obstacleView);
                        obstacles.add(obstacle);
                        break;
                    case 'X':
                        // Проверяем, что позиция танка еще не установлена
                        if (playerTankPosition != null) {
                            throw new IllegalArgumentException("Multiple tank positions found in level file");
                        }
                        playerTankPosition = position;
                        break;
                    case '_':
                        // Пустая клетка, ничего не делаем
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown symbol '" + symbol + "' in level file at position (" + x + ", " + y + ")");
                }
            }
        }
        
        if (playerTankPosition == null) {
            throw new IllegalArgumentException("Tank position (X) not found in level file");
        }
        
        List<AITank> aiTanks = new ArrayList<>(); // Пока пустой список, так как в файле AI танки не определены
        return new LevelData(obstacles, aiTanks, playerTankPosition);

    }
}
