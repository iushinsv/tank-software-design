package ru.mipt.bit.platformer;

public interface InputScheme {
    Direction processMovementInput(float currentProgress);
    boolean processActionInput();
}
