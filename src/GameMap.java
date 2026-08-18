import entities.Entity;

import java.util.HashMap;

public class GameMap {
    private final int height;
    private final int width; 
    private HashMap<Coordinates, Entity> map = new HashMap<>();

    public GameMap(int width, int height){
        this.width = width;
        this.height = height;
    }

    public void putEntity(Coordinates coordinates, Entity entity){
        if (coordinates.x > width || coordinates.y > height || coordinates.x < 1 || coordinates.y < 1){
            System.err.println("Entity вне координат");
        } else {
            map.put(coordinates, entity);
        }
    }

    public Entity getEntity(Coordinates coordinates){
        return map.get(coordinates);
    }

    public int getWidth(){
        return width;
    }

    public int getHeight(){
        return height;
    }
}

