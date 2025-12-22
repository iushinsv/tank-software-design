package ru.mipt.bit.platformer;

import java.util.List;

/**
 * Интерфейс логического уровня игры.
 * Реализует паттерн Наблюдатель для уведомления о изменениях объектов.
 */
public interface GameLevel {

    /**
     * Добавляет объект в уровень.
     */
    void addObject(GameObject object);

    /**
     * Удаляет объект из уровня.
     */
    void removeObject(GameObject object);

    /**
     * Получает все объекты уровня.
     */
    List<GameObject> getObjects();

    /**
     * Обновляет состояние всех объектов.
     */
    void update(float deltaTime);

    /**
     * Проверяет столкновения.
     */
    void checkCollisions();

    // /**
    //  * Интерфейс слушателя изменений уровня.
    //  */
    // interface LevelListener {
    //     void onObjectAdded(GameObject object);
    //     void onObjectRemoved(GameObject object);
    // }

    /**
     * Добавляет слушателя.
     */
    void addListener(LevelListener listener);

    /**
     * Удаляет слушателя.
     */
    void removeListener(LevelListener listener);
}
