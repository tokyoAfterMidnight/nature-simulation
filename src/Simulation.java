public class Simulation {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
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

        for (int width = 0; width < map.getWidth(); width++) {
            for (int height = 0; height < map.getHeight(); height++) {
                if 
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
