package ru.mipt.bit.platformer;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import java.util.Map;

public class KeyboardInputScheme implements InputScheme {
    private final Map<Integer, Direction> keyToDirection = Map.of(
        Keys.W, Direction.UP, Keys.UP, Direction.UP,
        Keys.S, Direction.DOWN, Keys.DOWN, Direction.DOWN,
        Keys.A, Direction.LEFT, Keys.LEFT, Direction.LEFT,
        Keys.D, Direction.RIGHT, Keys.RIGHT, Direction.RIGHT
    );

    @Override
    public Direction processMovementInput(float currentProgress) {
        if (currentProgress < 1f) {
            return null; // Уже движется, игнорировать ввод
        }

        for (var entry : keyToDirection.entrySet()) {
            if (Gdx.input.isKeyPressed(entry.getKey())) {
                return entry.getValue();
            }
        }
        return null;
    }

    // @Override
    // public Command processActionInput() {
    //     if (Gdx.input.isKeyJustPressed(Keys.SPACE)) {
    //         System.out.println("KeyboardInputScheme: SPACE key detected, creating ShootCommand");
    //         // Note: level will be set later in GameDesktopLauncher
    //         return new ShootCommand();
    //     }
    //     return null;
    // }

    @Override
    public Command processActionInput() {
        // if (Gdx.input.isKeyPressed(Keys.SPACE)) {
        //     System.out.println("KeyboardInputScheme: SPACE is pressed");
        // }
        if (Gdx.input.isKeyJustPressed(Keys.SPACE)) {
            System.out.println("KeyboardInputScheme: SPACE key detected, creating ShootCommand");
            return new ShootCommand();
        }
        return null;
    }

}
