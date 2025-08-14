package simulation.entity;

import simulation.coordinates.Coordinates;
import simulation.field.Field;

public abstract class Creature extends Entity {
    public abstract boolean isCellPassable(Coordinates coordinates, Field field);
    public abstract void interact(Entity entity, Field field, Coordinates target);
}
