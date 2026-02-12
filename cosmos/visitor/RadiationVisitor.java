package main.java.cosmos.visitor;

import main.java.cosmos.entity.*;

public class RadiationVisitor implements Visitor {

    @Override
    public void visit(Creature creature) {
        System.out.println("[RadiationVisitor] Radiation check on creature...");
    }

    @Override
    public void visit(Plant plant) {
        System.out.println("[RadiationVisitor] Radiation affects plant slightly...");
    }
}
