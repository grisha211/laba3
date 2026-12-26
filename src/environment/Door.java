package environment;

public final class Door {
    private final int id;
    private boolean open;
    private final Room firstRoom;
    private final Room secondRoom;
    public Door(int id, Room firstRoom, Room secondRoom){
       this.id = id;
       this.firstRoom = firstRoom;
       this.secondRoom = secondRoom;
    }
    public void open(){open = true;}
    public void close(){open = false;}
    public boolean isOpen(){return open;}
    public void reactToSignal() {
        if (isOpen()) {
            System.out.println("Но дверь уже была открыта.");
        } else if (Math.random() < 0.5) {
            open();
            System.out.println("Дверь отворилась, словно по сигналу.");
        }
    }
    public Room getOtherRoom(Room room){
        if (room == firstRoom){return secondRoom;}
        else {return firstRoom;}
    }
    @Override
    public boolean equals(Object obj){
        if (this==obj){return true;}
        if (obj == null|| getClass()!=obj.getClass()){return false;}
        Door other = (Door) obj;
        return this.id==other.id;
    }
    @Override
    public int hashCode(){return id;}
    @Override
    public String toString(){
        if (open){return "Дверь открыта";}
        else{return "Дверь закрыта";}
    }
}
