package ru.mipt.bit.platformer;

import java.util.List;

/**
 * Команда движения вниз.
 */
public class MoveDownCommand implements Command {
    
    @Override
    public boolean execute(Tank tank, GameField gameField, List<MovableObject> obstacles) {
        if (gameField.canMove(tank.getPosition(), Direction.DOWN, obstacles)) {
            tank.rotate(Direction.DOWN);
            // Здесь будет логика движения
            return true;
        }
        return false;
    }
}
