package ru.mipt.bit.platformer;

/**
 * Интерфейс для объектов, имеющих здоровье.
 */
public interface HasHealth {
    
    /**
     * Получить текущее здоровье.
     */
    int getHealth();
    
    /**
     * Установить текущее здоровье.
     */
    void setHealth(int health);
    
    /**
     * Получить максимальное здоровье.
     */
    int getMaxHealth();
    
    /**
     * Проверить, жив ли объект.
     */
    default boolean isAlive() {
        return getHealth() > 0;
    }
}
