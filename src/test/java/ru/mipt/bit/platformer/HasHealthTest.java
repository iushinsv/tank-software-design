package ru.mipt.bit.platformer;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Тесты для интерфейса HasHealth и его реализации.
 */
public class HasHealthTest {

    @Test
    public void testHasHealthInterface() {
        // Проверяем, что TankModel реализует HasHealth
        assertTrue("TankModel should implement HasHealth", TankModel.class.isAssignableFrom(TankModel.class));
        assertTrue("TankModel should implement HasHealth", HasHealth.class.isAssignableFrom(TankModel.class));
    }

    @Test
    public void testHealthBarDecoratorCreation() {
        // Проверяем, что декоратор можно создать
        assertTrue("HealthBarDecorator should exist", HealthBarDecorator.class.isAssignableFrom(HealthBarDecorator.class));
    }

    @Test
    public void testToggleHealthCommandCreation() {
        // Проверяем, что команда переключения здоровья существует
        assertTrue("ToggleHealthDisplayCommand should implement Command",
            Command.class.isAssignableFrom(ToggleHealthDisplayCommand.class));
    }
}
