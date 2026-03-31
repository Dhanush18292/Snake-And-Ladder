package entity;

import enums.ObstacleType;

public abstract class Obstacle {

    private int src;
    private int dest;

    public Obstacle(int src, int dest) {
        this.src = src;
        this.dest = dest;
    }

    public int getSrc() {
        return src;
    }


    public abstract ObstacleType getObstacleType();


}
