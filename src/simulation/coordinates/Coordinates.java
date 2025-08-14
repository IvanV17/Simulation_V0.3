package simulation.coordinates;

import simulation.field.Field;

import java.util.Random;

import static simulation.Settings.FIELD_HEIGHT;
import static simulation.Settings.FIELD_WIDTH;


public record Coordinates(int row, int column) {
    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public Coordinates generateRandomCoordinate(Field field) {
        Random random = new Random();
        int randomColumn = random.nextInt(field.getHeight());
        int randomRow = random.nextInt(field.getWidth());
        return new Coordinates(randomColumn, randomRow);
    }

    public boolean isValidCoordinates(int row, int column) {
        return row >= 0 && row < FIELD_HEIGHT && column >= 0 && column < FIELD_WIDTH;
    }


}
