package main.java.cosmos.entity;

import main.java.cosmos.flyweight.Species;

public class EntityInstance {

    private Species species;
    private int x;
    private int y;
    private int health;

    public EntityInstance(Species species, int x, int y, int health) {
        this.species = species;
        this.x = x;
        this.y = y;
        this.health = health;
    }

    public Species getSpecies() {
        return species;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = Math.max(0, health);
    }

    public void move(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    public void displayStatus() {
        System.out.println("[Instance] " + species.getName() +
                " position=(" + x + "," + y + ") health=" + health);
    }
}
