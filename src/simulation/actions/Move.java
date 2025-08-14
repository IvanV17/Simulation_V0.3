package simulation.actions;

import simulation.coordinates.Coordinates;
import simulation.entity.*;
import simulation.field.Field;
import simulation.pathFinder.PathFinder;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Move implements Action {
    @Override
    public void execute(Field field) {
        makeMove(field, Rabbit.class, Carrot.class);
        makeMove(field, Wolf.class, Rabbit.class);
    }

    private <T extends Creature, U extends Entity> void makeMove(
            Field field, Class<T> creatureClass, Class<U> targetClass) {
        List<Coordinates> creatures = new ArrayList<>();
        List<Coordinates> targets = new ArrayList<>();

        for (Map.Entry<Coordinates, Entity> entry : field.entityBank.entrySet()) {
            if (creatureClass.isInstance(entry.getValue())) {
                creatures.add(entry.getKey());
            } else if (targetClass.isInstance(entry.getValue())) {
                targets.add(entry.getKey());
            }
        }

        PathFinder pathFinder = new PathFinder();

        for (Coordinates creatureCoord : creatures) {
            List<Coordinates> shortestPath = null;

            for (Coordinates targetCoord : targets) {
                List<Coordinates> path = pathFinder.searchPath(creatureCoord, targetCoord, field);
                if (!path.isEmpty() && (shortestPath == null || path.size() < shortestPath.size())) {
                    shortestPath = path;
                }
            }

            if (shortestPath == null || shortestPath.size() <= 1) continue;

            Coordinates nextStep = shortestPath.get(1);
            Entity creature = field.getEntity(creatureCoord);
            Entity targetEntity = field.getEntity(nextStep);

            if (targetEntity != null) {
                ((Creature) creature).interact(targetEntity, field, nextStep);
            }

            if (field.getEntity(nextStep) == null) {
                field.delEntity(creatureCoord, creature);
                field.addEntity(nextStep, creature);
            }
        }
    }
}
