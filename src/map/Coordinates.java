package map;

import java.util.Objects;

public class Coordinates{
    int x;
    int y;

    public Coordinates(int x, int y) {
        this.x = x;
        this.y = y;
    }

    //переопределение equals
    //потому что хэшмап сравнивает значения в памяти, а не значения x y
    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (getClass() != o.getClass()) return false;
        Coordinates other = (Coordinates) o;
        return x == other.x && y == other.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x,y);
    }

}