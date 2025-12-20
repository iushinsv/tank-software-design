package ru.mipt.bit.platformer;

import com.badlogic.gdx.math.GridPoint2;

public class ObstacleModel {
    private GridPoint2 position;

    public ObstacleModel(GridPoint2 position) {
        this.position = new GridPoint2(position);
    }

    public GridPoint2 getPosition() { return position; }
}
