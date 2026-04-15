import java.util.Objects;

public class Coordinates{
    int x;
    int y;

    public Coordinates(int x, int y) {
        this.x = x;
        this.y = y;
    }

    //equals для проверки coordinates, 
    //потому что одинковые значения в coordinates могут дать разные значения в памяти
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