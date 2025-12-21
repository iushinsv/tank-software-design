package ru.mipt.bit.platformer;

/**
 * Интерфейс команды для паттерна Command.
 * Определяет контракт для команд движения танка.
 */
public interface Command {
    
    /**
     * Выполнить команду.
     * @param tank танк, над которым выполняется команда
     * @param gameField игровое поле для проверки возможности движения
     * @param obstacles список препятствий
     * @return true если команда выполнена успешно
     */
    boolean execute(Tank tank, GameField gameField, java.util.List<MovableObject> obstacles);
}
