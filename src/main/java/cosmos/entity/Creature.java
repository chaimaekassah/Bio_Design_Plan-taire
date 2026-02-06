package main.java.cosmos.entity;
import main.java.cosmos.visitor.Visitor;

public interface Creature {
    void displayInfo();
    void accept(Visitor visitor);
}
