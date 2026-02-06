package main.java.cosmos.entity;

import main.java.cosmos.visitor.Visitor;

public interface Plant {
    void displayInfo();
    void accept(Visitor visitor); // Indispensable pour le binôme
}