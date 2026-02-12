package main.java.cosmos.entity;

import main.java.cosmos.visitor.Visitor;

public class CreatureInstance implements Creature {

    private EntityInstance instanceData;
    private String typeName;

    public CreatureInstance(EntityInstance instanceData, String typeName) {
        this.instanceData = instanceData;
        this.typeName = typeName;
    }

    public EntityInstance getInstanceData() {
        return instanceData;
    }

    @Override
    public void displayInfo() {
        System.out.println("CreatureInstance [" + typeName + "]");
        instanceData.displayStatus();
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
