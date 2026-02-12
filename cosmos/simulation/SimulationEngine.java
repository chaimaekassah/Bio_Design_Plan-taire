package main.java.cosmos.simulation;

import main.java.cosmos.entity.*;
import main.java.cosmos.visitor.Visitor;

import java.util.ArrayList;
import java.util.List;

public class SimulationEngine {

    private List<Creature> creatures;
    private List<Plant> plants;

    public SimulationEngine() {
        creatures = new ArrayList<>();
        plants = new ArrayList<>();
    }

    public void addCreature(Creature c) {
        creatures.add(c);
    }

    public void addPlant(Plant p) {
        plants.add(p);
    }

    public void runStep(Visitor visitor) {

        System.out.println("\n--- Applying Visitor: " + visitor.getClass().getSimpleName() + " ---");

        for (Creature c : creatures) {
            c.accept(visitor);
        }

        for (Plant p : plants) {
            p.accept(visitor);
        }
    }

    public void displayWorld() {
        System.out.println("\n===== 🌍 WORLD STATE =====");

        for (Creature c : creatures) {
            c.displayInfo();
        }

        for (Plant p : plants) {
            p.displayInfo();
        }

        System.out.println("==========================\n");
    }
}
