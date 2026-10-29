import entities.*;
import map.Coordinates;
import map.GameMap;

public class Simulation {
    public static void main(String[] args) throws Exception {
        GameMap gameMap = new GameMap(10, 10);
        gameMap.putEntity(new Coordinates(2, 4), new Grass());
        gameMap.putEntity(new Coordinates(3, 4), new Grass());
        gameMap.putEntity(new Coordinates(8, 2), new Grass());

        gameMap.putEntity(new Coordinates(1, 1), new Rock());
        gameMap.putEntity(new Coordinates(1, 2), new Rock());

        gameMap.putEntity(new Coordinates(5, 5), new Tree());
        gameMap.putEntity(new Coordinates(6, 5), new Tree());

        gameMap.putEntity(new Coordinates(4, 1), new Herbivore());

        gameMap.putEntity(new Coordinates(8, 8), new Predator());

        //startSimulation(map);
        gameMap.printMap();
    }

//    public static void startSimulation(GameMap map){
//        while (true){
//
//            }
//        }
//    }

    public void pauseSimulation(){

    }
}
