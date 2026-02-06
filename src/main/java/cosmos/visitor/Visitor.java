package main.java.cosmos.visitor;


import main.java.cosmos.entity.*;

public interface Visitor {
    void visit(Creature creature);
    void visit(Plant plant);
}