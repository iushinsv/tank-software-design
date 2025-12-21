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
     * Данные уровня: препятствия, AI танки и позиция игрока
     */
    class LevelData {
        public final List<Obstacle> obstacles;
        public final List<AITank> aiTanks;
        public final GridPoint2 playerTankPosition;
        
        public LevelData(List<Obstacle> obstacles, List<AITank> aiTanks, GridPoint2 playerTankPosition) {
            this.obstacles = obstacles;
            this.aiTanks = aiTanks;
            this.playerTankPosition = playerTankPosition;
        }
    }

}
