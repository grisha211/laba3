package actors;

import environment.Position;
import environment.RoomLocation;
import environment.Trash;
import interfaces.Movable;

public final class Person implements Movable {
    private final int id;
    private final String name;
    private PersonState state;
    private Position position;
    public Person(int id, String name, PersonState state, Position position){
        this.id = id;
        this.name = name;
        this.position = position;
        this.state = PersonState.SLEEPING;
    }
    public void reactToNoise() {
        if (state == PersonState.SLEEPING) {
            if (Math.random() < 0.5) {
                state = PersonState.AWAKE_CALM;
                move(new Position(position.room(), RoomLocation.NEAR_BED));
                System.out.println("Пестренький проснулся от шума и опустил ноги на пол.");
            } else {
                System.out.println("Несмотря на шум, Пестренький продолжал крепко спать.");
            }
        }
    }
    public void reactToMachine() {
        if (state == PersonState.AWAKE_CALM) {
            if (Math.random() < 0.5) {
                state = PersonState.AWAKE_SCARED;
                System.out.println("Увидев машину, Пестренький испугался.");
            } else {
                System.out.println("Пестренький с любопытством наблюдал за машиной.");
            }
        }
    }
    @Override
    public void move(Position destination){position = destination;}
    public void hideInBed() {
        if (state == PersonState.AWAKE_SCARED) {
            move(new Position(position.room(), RoomLocation.ON_BED));
            System.out.println("Пестренький испуганно прыгнул обратно в постель.");
        }
    }
    public PersonState getState(){return state;}
    public Position getPosition(){return position;}
    @Override
    public boolean equals(Object obj){
        if (this==obj){return true;}
        if (obj == null|| getClass()!=obj.getClass()){return false;}
        Person other = (Person) obj;
        return this.id==other.id;
    }
    @Override
    public int hashCode(){return id;}
    @Override
    public String toString(){
        return ("Имя: " + name + ", состояние: " + state + ", положение: " + position);
    }
}
