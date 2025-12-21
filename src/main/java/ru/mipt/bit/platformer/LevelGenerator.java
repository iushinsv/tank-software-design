package ru.mipt.bit.platformer;

import com.badlogic.gdx.math.GridPoint2;
import java.util.List;

/**
 * Интерфейс для генерации уровней.
 * Определяет контракт для разных способов создания препятствий и позиции игрока.
 */
public interface LevelGenerator {
    
    /**
     * Генерирует уровень.
     * @return объект содержащий список препятствий и начальную позицию танка
     */
    LevelData generate();
    
    /**
     * Данные уровня: препятствия и позиция танка
     */
    class LevelData {
        public final List<Obstacle> obstacles;
        public final GridPoint2 tankPosition;
        
        public LevelData(List<Obstacle> obstacles, GridPoint2 tankPosition) {
            this.obstacles = obstacles;
            this.tankPosition = tankPosition;
        }
    }
}
