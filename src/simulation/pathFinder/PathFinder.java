package simulation.pathFinder;

import simulation.coordinates.Coordinates;
import simulation.entity.Creature;
import simulation.field.Field;

import java.util.*;

public class PathFinder {
    public List<Coordinates> searchPath(Coordinates start, Coordinates target, Field field) {
        Queue<Coordinates> queue = new LinkedList<>();
        Set<Coordinates> visited = new HashSet<>();
        Map<Coordinates, Coordinates> pathToTarget = new HashMap<>();
        Creature creature = (Creature) field.getEntity(start);

        queue.add(start);
        visited.add(start);
        pathToTarget.put(start, null);
        while (!queue.isEmpty()) {
            Coordinates current = queue.poll();
            if (current.equals(target)) {
                break;
            }
            int[][] directions = {{0, 1}, {1, 0}, {-1, 0}, {0, -1}};
            for (int[] dir : directions) {
                int newRow = current.getRow() + dir[0];
                int newColumn = current.getColumn() + dir[1];
                Coordinates nextStep = new Coordinates(newRow, newColumn);

                if (start.isValidCoordinates(newRow, newColumn) && creature.isCellPassable(nextStep, field) && !visited.contains(new Coordinates(newRow, newColumn))) {
                    queue.offer(nextStep);
                    visited.add(nextStep);
                    pathToTarget.put(nextStep, current);
                }
            }
        }
        if (!pathToTarget.containsKey(target)) {
            return Collections.emptyList();
        }
        return reversePath(pathToTarget, target);
    }

    //вспомогательная функция для построения обратного пути
    private List<Coordinates> reversePath(Map<Coordinates, Coordinates> pathToTarget, Coordinates end) {
        List<Coordinates> path = new ArrayList<>();
        Coordinates current = end;
        while (current != null) {
            path.add(current);
            current = pathToTarget.get(current);
        }
        Collections.reverse(path);
        return path;


    }
}
