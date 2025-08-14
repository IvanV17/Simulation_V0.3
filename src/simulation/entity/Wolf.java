package simulation.entity;

import simulation.coordinates.Coordinates;
import simulation.field.Field;

public class Wolf extends Creature {
    private int damage;

    @Override
    public boolean isCellPassable(Coordinates coordinates, Field field) {
        if (field.entityBank.containsKey(coordinates)) {
            Entity entity = field.getEntity(coordinates);
            return !(entity instanceof Block || entity instanceof Radiation || entity instanceof Wolf || entity instanceof Carrot);
        }
        return true;
    }

    @Override
    public void interact(Entity entity, Field field, Coordinates target) {
        if (entity instanceof Rabbit) {
            field.delEntity(target, entity);
        }
    }
}
