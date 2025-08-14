import simulation.actions.Move;
import simulation.consoleRenderer.ConsoleRenderer;
import simulation.coordinates.Coordinates;
import simulation.actions.factory.EntitiesFactory;
import simulation.field.Field;

public class Main {
    public static void main(String[] args) {
        int turnCount = 1;
        Field field = new Field();
        Move move = new Move();
        ConsoleRenderer render = new ConsoleRenderer();
        EntitiesFactory spawn = new EntitiesFactory();
        spawn.execute(field);

        while (true) {
            render.render(field);
            System.out.println(STR."Turn: \{turnCount}");
            turnCount++;
            System.out.println();

            Coordinates rabbitCoord = null;
            Coordinates carrotCoord = null;
            for (var entry : field.entityBank.entrySet()) {
                if (entry.getValue() instanceof simulation.entity.Rabbit) {
                    rabbitCoord = entry.getKey();
                } else if (entry.getValue() instanceof simulation.entity.Carrot) {
                    carrotCoord = entry.getKey();
                }
            }
            if (rabbitCoord == null || carrotCoord == null || rabbitCoord.equals(carrotCoord)) {
                break;
            }
            move.execute(field);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("The end");
    }
}