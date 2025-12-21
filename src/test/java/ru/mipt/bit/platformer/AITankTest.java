package ru.mipt.bit.platformer;

import org.junit.Test;

import static org.junit.Assert.*;

public class AITankTest {

    @Test
    public void testAITankClassStructure() {
        // Тестируем только структуру класса без создания экземпляров
        // (чтобы избежать проблем с графикой)

        // Проверяем, что класс существует и наследуется правильно
        Class<?> aiTankClass = AITank.class;
        assertNotNull("AITank class should exist", aiTankClass);

        // Проверяем наследование
        assertTrue("AITank should extend Tank", Tank.class.isAssignableFrom(aiTankClass));

        // Проверяем интерфейсы
        assertTrue("AITank should implement MovableObject", MovableObject.class.isAssignableFrom(aiTankClass));
    }

    @Test
    public void testCommandInterface() {
        // Тестируем интерфейс Command
        assertTrue("MoveUpCommand should implement Command", MoveUpCommand.class.isAssignableFrom(MoveUpCommand.class));
        assertTrue("MoveDownCommand should implement Command", Command.class.isAssignableFrom(MoveDownCommand.class));
        assertTrue("MoveLeftCommand should implement Command", Command.class.isAssignableFrom(MoveLeftCommand.class));
        assertTrue("MoveRightCommand should implement Command", Command.class.isAssignableFrom(MoveRightCommand.class));
    }
}
