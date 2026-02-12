package main.java.cosmos.visitor;

import main.java.cosmos.entity.*;

public class GravityVisitor implements Visitor {

    @Override
    public void visit(Creature creature) {
        System.out.println("[GravityVisitor] Gravity applied on creature.");
    }

    @Override
    public void visit(Plant plant) {
        System.out.println("[GravityVisitor] Plant not affected by gravity.");
    }
}
