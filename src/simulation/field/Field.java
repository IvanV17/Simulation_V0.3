package simulation.field;

import simulation.coordinates.Coordinates;
import simulation.entity.Entity;

import java.util.HashMap;

import static simulation.Settings.FIELD_HEIGHT;
import static simulation.Settings.FIELD_WIDTH;

public class Field {

    public final HashMap<Coordinates, Entity> entityBank = new HashMap<>();

    public int getWidth() {
        return FIELD_WIDTH;
    }

    public int getHeight() {
        return FIELD_HEIGHT;
    }

    public void addEntity(Coordinates coordinates, Entity entity) {
        entityBank.put(coordinates, entity);
    }

    public void delEntity(Coordinates coordinates, Entity entity) {
        entityBank.remove(coordinates, entity);
    }

    public Entity getEntity(Coordinates coordinates) {
        return entityBank.get(coordinates);
    }

    public boolean isCellEmpty(Coordinates coordinates) {
        return !entityBank.containsKey(coordinates);
    }
}
