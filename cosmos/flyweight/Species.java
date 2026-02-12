package main.java.cosmos.flyweight;

// Données lourdes partagées
public class Species {
    private String name;
    private String dnaSequence; // Simulation de donnée lourde

    public Species(String name, String dna) {
        this.name = name;
        this.dnaSequence = dna;
        System.out.println("=> [Flyweight] Espèce chargée en mémoire : " + name);
    }

    public String getName() { return name; }
}
