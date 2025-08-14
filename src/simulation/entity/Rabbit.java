package simulation.entity;

import simulation.coordinates.Coordinates;
import simulation.field.Field;
import simulation.pathFinder.PathFinder;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


public class Rabbit extends Creature {
    @Override
    public boolean isCellPassable(Coordinates coordinates, Field field) {
        if (field.entityBank.containsKey(coordinates)) {
            Entity entity = field.getEntity(coordinates);
            return !(entity instanceof Block || entity instanceof Radiation || entity instanceof Wolf || entity instanceof Rabbit);
        }
        return true;
    }
    @Override
    public void interact(Entity entity, Field field, Coordinates target) {
        if (entity instanceof Carrot) {
            field.delEntity(target, entity);
        } else if (entity instanceof Wolf) {
            field.delEntity(target, this);
        }
    }
}
