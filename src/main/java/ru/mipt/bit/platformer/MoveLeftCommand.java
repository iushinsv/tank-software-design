package ru.mipt.bit.platformer;

import java.util.List;

/**
 * Команда движения влево.
 */
public class MoveLeftCommand implements Command {
    
    @Override
    public boolean execute(Tank tank, GameField gameField, List<MovableObject> obstacles) {
        if (gameField.canMove(tank.getPosition(), Direction.LEFT, obstacles)) {
            tank.rotate(Direction.LEFT);
            // Здесь будет логика движения
            return true;
        }
        return false;
    }
}
