package main.java.cosmos.visitor;

import main.java.cosmos.entity.*;

public class AtmosphericVisitor implements Visitor {

    @Override
    public void visit(Creature creature) {

        if (creature instanceof CreatureInstance) {
            CreatureInstance ci = (CreatureInstance) creature;
            EntityInstance data = ci.getInstanceData();

            data.setHealth(data.getHealth() - 10);

            System.out.println("[AtmosphericVisitor] Creature loses 10 HP -> " + data.getHealth());
        }
    }

    @Override
    public void visit(Plant plant) {

        if (plant instanceof PlantInstance) {
            PlantInstance pi = (PlantInstance) plant;
            EntityInstance data = pi.getInstanceData();

            data.setHealth(data.getHealth() - 3);

            System.out.println("[AtmosphericVisitor] Plant loses 3 HP -> " + data.getHealth());
        }
    }
}
