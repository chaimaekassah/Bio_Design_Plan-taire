package main.java;

import main.java.cosmos.factory.*;
import main.java.cosmos.entity.*;
import main.java.cosmos.flyweight.*;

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
    }
}