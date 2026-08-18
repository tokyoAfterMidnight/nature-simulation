import entities.*;

public class Simulation {
    public static void main(String[] args) throws Exception {
        GameMap map = new GameMap(10, 10);
        map.putEntity(new Coordinates(2, 4), new Grass());
        map.putEntity(new Coordinates(3, 4), new Grass());
        map.putEntity(new Coordinates(8, 2), new Grass());

        map.putEntity(new Coordinates(1, 1), new Rock());
        map.putEntity(new Coordinates(1, 2), new Rock());

        map.putEntity(new Coordinates(5, 5), new Tree());
        map.putEntity(new Coordinates(6, 5), new Tree());

        map.putEntity(new Coordinates(4, 1), new Herbivore());

        map.putEntity(new Coordinates(8, 8), new Predator());

        for (int height = 1; height <= map.getHeight(); height++) {
            for (int width = 1; width <= map.getWidth(); width++) {
                Entity entity = map.getEntity(new Coordinates(width, height));
                if (entity == null){
                    System.out.print(".");
                } else {
                    System.out.print(entity.getSymbol());
                }
            }
            System.out.println();
        }
    }



    // public void nextTurn(){

    // }

    // public void startSimulation(){

    // }

    // public void pauseSimulation(){

    // }
}
