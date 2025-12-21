package ru.mipt.bit.platformer;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Базовая реализация игрового уровня с паттерном Наблюдатель.
 */
public class BasicGameLevel implements GameLevel {
    private final List<GameObject> objects = new ArrayList<>();
    private final List<LevelListener> listeners = new ArrayList<>();

    @Override
    public void addObject(GameObject object) {
        objects.add(object);
        notifyObjectAdded(object);
    }

    @Override
    public void removeObject(GameObject object) {
        if (objects.remove(object)) {
            notifyObjectRemoved(object);
            object.dispose();
        }
    }

    @Override
    public List<GameObject> getObjects() {
        return new ArrayList<>(objects);
    }

    @Override
    public void update(float deltaTime) {
        // Обновляем все объекты
        for (GameObject object : objects) {
            object.update(deltaTime);
        }

        // Удаляем объекты, которые должны быть удалены
        Iterator<GameObject> iterator = objects.iterator();
        while (iterator.hasNext()) {
            GameObject object = iterator.next();
            if (object.shouldBeRemoved()) {
                iterator.remove();
                notifyObjectRemoved(object);
                object.dispose();
            }
        }
    }

    @Override
    public void checkCollisions() {
        List<GameObject> currentObjects = getObjects();

        for (int i = 0; i < currentObjects.size(); i++) {
            GameObject obj1 = currentObjects.get(i);

            // Проверяем столкновения с другими объектами
            for (int j = i + 1; j < currentObjects.size(); j++) {
                GameObject obj2 = currentObjects.get(j);

                if (obj1.getPosition().equals(obj2.getPosition())) {
                    handleCollision(obj1, obj2);
                }
            }
        }
    }

    private void handleCollision(GameObject obj1, GameObject obj2) {
        // Пуля сталкивается с чем угодно - уничтожается
        if (obj1 instanceof Bullet) {
            ((Bullet) obj1).destroy();
        }
        if (obj2 instanceof Bullet) {
            ((Bullet) obj2).destroy();
        }

        // Если пуля сталкивается с танком, наносим урон
        if ((obj1 instanceof Bullet && obj2 instanceof Tank) ||
            (obj2 instanceof Bullet && obj1 instanceof Tank)) {

            Bullet bullet = (obj1 instanceof Bullet) ? (Bullet) obj1 : (Bullet) obj2;
            Tank tank = (obj1 instanceof Tank) ? (Tank) obj1 : (Tank) obj2;

            tank.setHealth(tank.getHealth() - bullet.getDamage());
        }
    }

    @Override
    public void addListener(LevelListener listener) {
        listeners.add(listener);
    }

    @Override
    public void removeListener(LevelListener listener) {
        listeners.remove(listener);
    }

    private void notifyObjectAdded(GameObject object) {
        for (LevelListener listener : listeners) {
            listener.onObjectAdded(object);
        }
    }

    private void notifyObjectRemoved(GameObject object) {
        for (LevelListener listener : listeners) {
            listener.onObjectRemoved(object);
        }
    }
}
