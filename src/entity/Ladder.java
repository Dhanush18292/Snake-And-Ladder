package entity;

import enums.ObstacleType;

public class Ladder extends Obstacle{


    public Ladder(int src, int dest) {
        super(src, dest);
    }

    @Override
    public ObstacleType getObstacleType() {
        return ObstacleType.LADDER;
    }
}
