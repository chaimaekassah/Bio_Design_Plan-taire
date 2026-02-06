package main.java.cosmos.factory;

import main.java.cosmos.entity.*;
import main.java.cosmos.visitor.Visitor;

public class VulcanFactory implements PlanetFactory {
    @Override
    public Creature createCreature() {
        return new Creature() {
            @Override public void displayInfo() { System.out.println("Créature de Feu de Vulcan"); }
            @Override public void accept(Visitor v) { v.visit(this); }
        };
    }

    @Override
    public Plant createPlant() {
        return new Plant() {
            @Override public void displayInfo() { System.out.println("Fleur de Lave de Vulcan"); }
            @Override public void accept(Visitor v) { v.visit(this); }
        };
    }
}