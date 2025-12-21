package ru.mipt.bit.platformer;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import java.util.Map;

public class InputHandler {
    private final InputScheme inputScheme;
    private final ToggleHealthDisplayCommand toggleHealthCommand;

    public InputHandler(InputScheme inputScheme) {
        this.inputScheme = inputScheme;
        this.toggleHealthCommand = new ToggleHealthDisplayCommand();
    }

    public Direction processMovementInput(float currentProgress) {
        return inputScheme.processMovementInput(currentProgress);
    }

    public boolean processActionInput() {
        return inputScheme.processActionInput();
    }

    /**
     * Обрабатывает специальные команды (например, отображение здоровья).
     * Вызывается каждый кадр для проверки нажатий клавиш.
     */
    public void processSpecialCommands() {
        // Проверяем нажатие клавиши L для переключения отображения здоровья
        if (Gdx.input.isKeyJustPressed(Keys.L) || Gdx.input.isKeyJustPressed(Keys.L & 0xFF)) {
            System.out.println("L key pressed! Toggling health bars from " + toggleHealthCommand.isHealthBarsVisible());
            toggleHealthCommand.execute(null, null, null); // Команда не зависит от параметров
            System.out.println("Health bars now: " + toggleHealthCommand.isHealthBarsVisible());
        }
    }

    /**
     * Получить команду переключения отображения здоровья.
     */
    public ToggleHealthDisplayCommand getToggleHealthCommand() {
        return toggleHealthCommand;
    }
}


// public class InputHandler {
//     private final Map<Integer, Direction> keyToDirection = Map.of(
//         Keys.W, Direction.UP, Keys.UP, Direction.UP,
//         Keys.S, Direction.DOWN, Keys.DOWN, Direction.DOWN,
//         Keys.A, Direction.LEFT, Keys.LEFT, Direction.LEFT,
//         Keys.D, Direction.RIGHT, Keys.RIGHT, Direction.RIGHT
//     );

//     /**
//      * Обрабатывает ввод для движения. Возвращает направление, если нажата клавиша движения,
//      * иначе null. Только если танк не движется (progress == 1f).
//      */
//     public Direction processMovementInput(float currentProgress) {
//         if (currentProgress < 1f) {
//             return null; // Уже движется, игнорировать ввод
//         }

//         for (var entry : keyToDirection.entrySet()) {
//             if (Gdx.input.isKeyPressed(entry.getKey())) {
//                 return entry.getValue();
//             }
//         }
//         return null;
//     }

//     /**
//      * Заглушка для будущих действий (например, стрельба по пробелу).
//      * Пока возвращает false.
//      */
//     public boolean processActionInput() {
//         if (Gdx.input.isKeyPressed(Keys.SPACE)) {
//             // В будущем: tank.shoot() или что-то подобное
//             return true;
//         }
//         return false;
//     }
// }
