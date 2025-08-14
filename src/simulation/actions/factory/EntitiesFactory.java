package simulation.actions.factory;

import simulation.Settings;
import simulation.actions.Action;
import simulation.coordinates.Coordinates;
import simulation.entity.*;
import simulation.field.Field;

public class EntitiesFactory implements Action {
    @Override
    public void execute(Field field) {
        spawnALLEntities(field);
    }

    private void spawnALLEntities(Field field) {
        spawnRabbit(field);
        spawnCarrot(field);
        spawnWolf(field);
        spawnBlock(field);
        spawnRadiation(field);
    }

    private <T extends Entity> void spawnEntity(Field field, T entity, int count) {
        Coordinates coordinates = new Coordinates(field.getWidth(), field.getHeight());
        for (int i = 1; i <= count; i++) {
            field.addEntity(coordinates.generateRandomCoordinate(field), entity);
        }
    }

    private void spawnWolf(Field field) {
        spawnEntity(field, new Wolf(), Settings.WOLF_COUNT);
    }

    private void spawnRadiation(Field field) {
        spawnEntity(field, new Radiation(), Settings.RADIATION_COUNT);
    }

    private void spawnRabbit(Field field) {
        spawnEntity(field, new Rabbit(), Settings.RABBIT_COUNT);
    }

    private void spawnCarrot(Field field) {
        spawnEntity(field, new Carrot(), Settings.CARROT_COUNT);
    }

    private void spawnBlock(Field field) {
        spawnEntity(field, new Block(), Settings.BLOCK_COUNT);
    }

}
