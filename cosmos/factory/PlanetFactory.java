package main.java.cosmos.factory;


import main.java.cosmos.entity.*;

public interface PlanetFactory {
    Creature createCreature();
    Plant createPlant();
}