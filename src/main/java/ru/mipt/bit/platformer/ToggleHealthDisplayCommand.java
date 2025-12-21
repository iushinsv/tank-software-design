package ru.mipt.bit.platformer;

/**
 * Команда для переключения отображения полосок здоровья.
 * Использует паттерн Command.
 */
public class ToggleHealthDisplayCommand implements Command {

    private boolean healthBarsVisible = true; // Включаем по умолчанию для видимости

    @Override
    public boolean execute(Tank tank, GameField gameField, java.util.List<MovableObject> obstacles) {
        // Эта команда не зависит от конкретного танка или поля
        // Она просто переключает глобальное состояние
        healthBarsVisible = !healthBarsVisible;
        return true;
    }

    /**
     * Проверить, должны ли отображаться полоски здоровья.
     */
    public boolean isHealthBarsVisible() {
        return healthBarsVisible;
    }

    /**
     * Принудительно установить видимость полосок.
     */
    public void setHealthBarsVisible(boolean visible) {
        this.healthBarsVisible = visible;
    }
}
