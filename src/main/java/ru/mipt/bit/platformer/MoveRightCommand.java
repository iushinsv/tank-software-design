package ru.mipt.bit.platformer;

import java.util.List;

/**
 * Команда движения вправо.
 */
public class MoveRightCommand implements Command {
    
    @Override
    public boolean execute(Tank tank, GameField gameField, List<MovableObject> obstacles) {
        if (gameField.canMove(tank.getPosition(), Direction.RIGHT, obstacles)) {
            tank.rotate(Direction.RIGHT);
            // Здесь будет логика движения
            return true;
        }
        return false;
    }
}
