import java.util.HashMap;

public class GameMap {
    private final int height;
    private final int width; 
    HashMap<Coordinates, Entity> map = new HashMap<>();

    public GameMap(int width, int height){
        this.width = width;
        this.height = height;
    }

    public void putEntity(Coordinates coordinates, Entity entity){
        if (coordinates.x > width || coordinates.y > height || coordinates.x <= 0 || coordinates.y <= 0){
            System.err.println("Entity вне координат");
        } else {
            map.put(coordinates, entity);
        }
    }

    public int getWidth(){
        return width;
    }

    public int getHeight(){
        return height;
    }
}

