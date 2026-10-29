package entities;

import map.Coordinates;

abstract public class Creature extends Entity{
    private int speed;
    private int hp;
    Coordinates coordinates;
    /*/Метод, который будет давать возможность живым объектам передвигаться.
    Общие правила:
    1. можно передвигаться только на одну клетку возле себя за один ход
    2. можно передвигаться только если клетка не занята
     */
    public abstract void makeMove();
};
