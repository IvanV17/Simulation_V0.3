package simulation.consoleRenderer;

import simulation.coordinates.Coordinates;
import simulation.entity.Entity;
import simulation.field.Field;

public class ConsoleRenderer {
    public void render(Field field) {
        for (int i = field.getHeight() - 1; i >= 0; i--) {
            for (int j = 0; j < field.getWidth(); j++) {
                Coordinates coordinates = new Coordinates(i, j);
                if (field.isCellEmpty(coordinates)) {
                    System.out.print("\uD83D\uDFE9");
                } else {
                    Entity entity = field.getEntity(coordinates);
                    System.out.print(getEntityImage(entity));
                }
            }
            System.out.println();
        }
    }

    private String getEntityImage(Entity entity) {
        return switch (entity.getClass().getSimpleName()) {
            case "Carrot" -> "\uD83E\uDD55";
            case "Rabbit" -> "\uD83D\uDC07";
            case "Block" -> "\uD83D\uDEA7";
            case "Radiation" -> "☢️";
            case "Wolf" -> "\uD83D\uDC3A";
            default -> throw new IllegalArgumentException("Unknown simulation.entity type");
        };
    }

}
