package main.java.cosmos.factory;

import main.java.cosmos.entity.*;
import main.java.cosmos.visitor.Visitor;

public class ArcticFactory implements PlanetFactory {

    @Override
    public Creature createCreature() {
        // On crée une créature anonyme spécifique au monde arctique
        return new Creature() {
            @Override
            public void displayInfo() {
                System.out.println("SnowYeti : Fourrure épaisse, résiste au froid extrême.");
            }

            @Override
            public void accept(Visitor v) {
                v.visit(this);
            }
        };
    }

    @Override
    public Plant createPlant() {
        // On crée une plante anonyme spécifique au monde arctique
        return new Plant() {
            @Override
            public void displayInfo() {
                System.out.println("FrostFern : Feuilles de glace, survit sans lumière solaire.");
            }

            @Override
            public void accept(Visitor v) {
                v.visit(this);
            }
        };
    }
}