package ru.mipt.bit.platformer;

/**
 * Интерфейс слушателя изменений уровня.
 * Реализует паттерн Наблюдатель.
 */
public interface LevelListener {
    void onObjectAdded(GameObject object);
    void onObjectRemoved(GameObject object);
}
