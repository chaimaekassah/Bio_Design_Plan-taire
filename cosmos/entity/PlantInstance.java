package main.java.cosmos.entity;

import main.java.cosmos.visitor.Visitor;

public class PlantInstance implements Plant {

    private EntityInstance instanceData;
    private String typeName;

    public PlantInstance(EntityInstance instanceData, String typeName) {
        this.instanceData = instanceData;
        this.typeName = typeName;
    }

    public EntityInstance getInstanceData() {
        return instanceData;
    }

    @Override
    public void displayInfo() {
        System.out.println("PlantInstance [" + typeName + "]");
        instanceData.displayStatus();
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
