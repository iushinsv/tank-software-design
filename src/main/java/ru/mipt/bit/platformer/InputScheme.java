package ru.mipt.bit.platformer;

public interface InputScheme {
    Direction processMovementInput(float currentProgress);
    Command processActionInput();
}
