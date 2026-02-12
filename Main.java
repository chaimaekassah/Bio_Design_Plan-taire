package main.java;

import main.java.cosmos.factory.*;
import main.java.cosmos.entity.*;
import main.java.cosmos.flyweight.*;
import main.java.cosmos.simulation.*;
import main.java.cosmos.visitor.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("========== TEST INFRASTRUCTURE - ÉTUDIANT A ==========");

        // 1. TEST DE L'ABSTRACT FACTORY
        // On initialise une usine spécifique (Vulcan)
        System.out.println("\n[1] Test Abstract Factory (Vulcan World):");
        PlanetFactory vulcanFactory = new VulcanFactory();

        Creature myCreature = vulcanFactory.createCreature();
        Plant myPlant = vulcanFactory.createPlant();

        myCreature.displayInfo();
        myPlant.displayInfo();

        // 2. TEST DU FLYWEIGHT
        System.out.println("\n[2] Test Flyweight (Gestion de la mémoire):");

        // On demande une espèce "Dragon de Feu" deux fois
        Species s1 = SpeciesFactory.getSpecies("Dragon_Feu");
        Species s2 = SpeciesFactory.getSpecies("Dragon_Feu");

        // On demande une espèce différente
        Species s3 = SpeciesFactory.getSpecies("Phoenix_Solaire");

        System.out.println("\n--- Vérification du partage d'instance ---");
        if (s1 == s2) {
            System.out.println("✅ SUCCÈS : s1 et s2 pointent vers la même zone mémoire.");
        } else {
            System.out.println("❌ ERREUR : Le Flyweight a créé deux objets identiques.");
        }

        if (s1 != s3) {
            System.out.println("✅ SUCCÈS : s1 et s3 sont bien des objets différents.");
        }

        System.out.println("\n======================================================");


        // ======================================================
        // PARTIE ÉTUDIANTE B : Visitor + Instances + Simulation
        // ======================================================

        System.out.println("\n\n========== TEST LOGIQUE & SIMULATION - ÉTUDIANTE B ==========");

        // 3. TEST DES INSTANCES LÉGÈRES (EntityInstance)
        System.out.println("\n[3] Test EntityInstance (Flyweight Léger):");

        EntityInstance creatureData = new EntityInstance(s1, 10, 20, 100);
        EntityInstance plantData = new EntityInstance(s3, 5, 8, 60);

        creatureData.displayStatus();
        plantData.displayStatus();


        // 4. CRÉATION DES INSTANCES RÉELLES (CreatureInstance / PlantInstance)
        System.out.println("\n[4] Création des Instances du Monde:");

        CreatureInstance creatureInstance = new CreatureInstance(creatureData, "Dragon_Feu");
        PlantInstance plantInstance = new PlantInstance(plantData, "Phoenix_Solaire");

        creatureInstance.displayInfo();
        plantInstance.displayInfo();


        // 5. TEST VISITOR
        System.out.println("\n[5] Test Visitor Pattern:");

        Visitor gravityVisitor = new GravityVisitor();
        Visitor atmosphericVisitor = new AtmosphericVisitor();

        System.out.println("\n--- Application GravityVisitor ---");
        creatureInstance.accept(gravityVisitor);
        plantInstance.accept(gravityVisitor);

        System.out.println("\n--- Application AtmosphericVisitor ---");
        creatureInstance.accept(atmosphericVisitor);
        plantInstance.accept(atmosphericVisitor);


        // 6. TEST SIMULATION ENGINE
        System.out.println("\n[6] Test Simulation Engine:");

        SimulationEngine engine = new SimulationEngine();

        engine.addCreature(creatureInstance);
        engine.addPlant(plantInstance);

        System.out.println("\n--- État initial du monde ---");
        engine.displayWorld();

        System.out.println("\n--- Tour 1 ---");
        engine.runStep(gravityVisitor);
        engine.runStep(atmosphericVisitor);

        System.out.println("\n--- État final du monde ---");
        engine.displayWorld();

        System.out.println("\n============================================================");
    }
}
