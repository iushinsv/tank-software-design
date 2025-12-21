package ru.mipt.bit.platformer;

import java.util.List;

/**
 * Команда движения вверх.
 */
public class MoveUpCommand implements Command {
    
    @Override
    public boolean execute(Tank tank, GameField gameField, List<MovableObject> obstacles) {
        if (gameField.canMove(tank.getPosition(), Direction.UP, obstacles)) {
            tank.rotate(Direction.UP);
            // Здесь будет логика движения
            return true;
        }
        return false;
    }
}
