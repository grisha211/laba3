package actors;

import environment.*;
import exceptions.DoorClosedException;
import interfaces.Movable;

import java.util.ArrayList;

public final class CleaningMachine implements Movable {
    private class Battery{
        private int charge;
        public Battery(int charge){
            if(charge<0){
                throw new IllegalArgumentException("Заряд не может быть отрицательным");
            }
            else if (charge>100){
                throw new IllegalArgumentException("Заряд не может быть больше 100 процентов");
            }
            this.charge = charge;
        }

        public int getCharge() {return charge;}
        public boolean isEmpty(){return charge==0;}
        public boolean consume (int amount){
            if (amount<=0){
                throw new IllegalArgumentException("Расход заряда на операцию должен быть положительным");
            }
            else if(amount>charge){return false;}
            else{
                charge-=amount;
                return true;
            }
        }
    }
    private class DustContainer{
        private final int capacity;
        private int collectedTrash;
        public DustContainer(int capacity){
            if (capacity<=0){
                throw new IllegalArgumentException("Вместимость должна быть положительной");
            }
            this.capacity = capacity;
        }
        public boolean addTrash(){
            if (!isFull()){
                collectedTrash++;
                return true;
            }
            else{return false;}
        }
        public boolean isFull(){return collectedTrash==capacity;}
        public void empty(){collectedTrash = 0;}
        public int getCollectedTrash(){return collectedTrash;}
    }
    private final int id;
    private final int height;
    private Position position;
    private final Battery battery;
    private final DustContainer dustContainer;
    public CleaningMachine(int id, int height, int initialCharge, int containerCapacity, Position position){
        this.id = id;
        if (height <= 0) {
            throw new IllegalArgumentException(
                    "Высота машины должна быть положительной"
            );
        }
        this.height = height;
        this.position = position;
        this.battery = new Battery(initialCharge);
        this.dustContainer = new DustContainer(containerCapacity);
    }
    @Override
    public void move(Position destination){
        if (battery.consume(5)){
            Room previousRoom = position.room();
            position = destination;
            switch (position.location()) {
                case NEAR_BED -> System.out.println("Машинка оказалась возле кровати Пестренького.");
                case UNDER_BED -> System.out.println("Машина юркнула под кровать.");
                case UNDER_TABLE -> System.out.println("Машина забралась под стол.");
                case AT_DOOR -> {
                    if (previousRoom != position.room()) {
                        System.out.println("Машинка переползла в соседнюю комнату.");
                    } else {
                        System.out.println("Машинка оказалась около двери.");
                    }
                }
                case FLOOR -> System.out.println("Машинка поползла в середину комнаты.");

            }
            if (battery.isEmpty()) {
                System.out.println("Аккумулятор машинки полностью разрядился.");
            }
        }
    }
    public void clean(){
        Room currentRoom = position.room();
        ArrayList<Trash> trash = currentRoom.getTrashAt(position.location());
        int before = dustContainer.getCollectedTrash();
        for(Trash item : trash) {
            if (dustContainer.isFull() || !battery.consume(1)) {
                break;
            }
            if (currentRoom.removeTrash(item)) {
                dustContainer.addTrash();
            }
        }
        int collected = dustContainer.getCollectedTrash() - before;
        if (collected > 0) {
            System.out.println("Машинка собрала мусор в количестве " + collected + " шт.");
            if (dustContainer.isFull()) {
                System.out.println("Мусорный контейнер машинки полностью заполнился.");
            }

            if (battery.isEmpty()) {
                System.out.println("Аккумулятор машинки полностью разрядился.");
            }
        }
    }
    public void makeNoise(){
        System.out.println("Уборочная машина начала гудеть.");
    }
    public void whistle(Door door){
        System.out.println("Уборочная машина засвистела.");
        door.reactToSignal();
    }
    public void passThrough(Door door) throws DoorClosedException{
        if (!door.isOpen()){
            throw new DoorClosedException();
        }
        Room nextRoom = door.getOtherRoom(position.room());
        move(new Position(nextRoom,RoomLocation.AT_DOOR));
    }
    public Position getPosition(){
        return position;
    }
    public int getHeight(){
        return height;
    }
    public int getCharge(){
        return battery.getCharge();
    }
    public int getCollectedTrash(){
        return dustContainer.getCollectedTrash();
    }
    @Override
    public boolean equals(Object obj){
        if (this==obj){return true;}
        if (obj == null|| getClass()!=obj.getClass()){return false;}
        CleaningMachine other = (CleaningMachine) obj;
        return this.id==other.id;
    }
    @Override
    public int hashCode(){return id;}
    @Override
    public String toString(){
        return ("Положение машинки: " + position + ", заряд: " + getCharge() +"%" +", количество собранного мусора: " + getCollectedTrash());
    }
}
