package main.java.cosmos.flyweight;

import java.util.HashMap;
import java.util.Map;

public class SpeciesFactory {
    private static final Map<String, Species> speciesCache = new HashMap<>();

    public static Species getSpecies(String name) {
        if (!speciesCache.containsKey(name)) {
            // Création unique
            speciesCache.put(name, new Species(name, "ATGC_LONG_DNA_SEQUENCE_" + name));
        }
        return speciesCache.get(name);
    }
}