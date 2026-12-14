package map;

import entities.Entity;

import java.util.HashMap;

public class GameMap {
    private final int height;
    private final int width;
    private final HashMap<Coordinates, Entity> map = new HashMap<>();

    public GameMap(int width, int height){
        this.width = width;
        this.height = height;
    }

    public void putEntity(Coordinates coordinates, Entity entity){
        if (coordinates.x > width || coordinates.y > height || coordinates.x < 1 || coordinates.y < 1){
            throw new IllegalArgumentException("Entity вне координат");
        }
        if (map.containsKey(coordinates)) {
            throw new IllegalArgumentException("Клетка уже занята");
        }
        map.put(coordinates, entity);
    }

    public Entity getEntity(Coordinates coordinates){
        return map.get(coordinates);
    }

    public void printMap() {
        for (int y = 1; y <= getHeight(); y++) {
            for (int x = 1; x <= getWidth(); x++) {
                Entity entity = getEntity(new Coordinates(x, y));
                if (entity == null) {
                    System.out.print(" . ");
                } else {
                    System.out.print(entity.getSymbol());
                }
            }
            System.out.println();
        }
    }

    public int getWidth(){
        return width;
    }

    public int getHeight(){
        return height;
    }
}

