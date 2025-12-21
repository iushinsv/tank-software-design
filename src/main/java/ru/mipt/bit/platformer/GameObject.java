package ru.mipt.bit.platformer;

/**
 * Базовый интерфейс для всех объектов игры.
 */
public interface GameObject extends Renderable {

    /**
     * Обновляет состояние объекта.
     */
    void update(float deltaTime);

    /**
     * Проверяет, должен ли объект быть удален.
     */
    boolean shouldBeRemoved();

    /**
     * Получает позицию объекта.
     */
    com.badlogic.gdx.math.GridPoint2 getPosition();

    /**
     * Освобождает ресурсы объекта.
     */
    void dispose();
}
