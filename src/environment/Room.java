package environment;

import java.util.ArrayList;
import furniture.*;
public final class Room {
    private final int id;
    private final String name;
    public Room(int id, String name){
        this.id = id;
        this.name = name;
    }
    private final ArrayList<Furniture> furniture = new ArrayList<>();
    private final ArrayList<Trash> trash = new ArrayList<>();
    public void addFurniture(Furniture furniture){
        this.furniture.add(furniture);
    }
    public void addTrash(Trash trash){
        this.trash.add(trash);
    }
    public ArrayList<Furniture> getFurniture(){return new ArrayList<>(furniture);}
    public boolean removeTrash(Trash trash){return this.trash.remove(trash);}
    public boolean isClean(){return trash.isEmpty();}
    public ArrayList<Trash> getTrashAt(RoomLocation location){
        ArrayList<Trash> result = new ArrayList<>();
        for (Trash item : trash){
            if(item.getPosition().location()==location){
                result.add(item);
            }
        }
        return result;
    }
    @Override
    public boolean equals(Object obj){
        if (this==obj){return true;}
        if (obj == null|| getClass()!=obj.getClass()){return false;}
        Room other = (Room) obj;
        return this.id==other.id;
    }
    @Override
    public int hashCode(){return id;}
    @Override
    public String toString(){
        return name;
    }
}
