package furniture;

import environment.RoomLocation;
import environment.Trash;

public abstract class Furniture {
    private final int id;
    private final int clearance;
    protected Furniture(int id, int clearance){
        this.id= id;
        if (clearance <= 0) {
            throw new IllegalArgumentException(
                    "Просвет под мебелью должен быть положительным"
            );
        }
        this.clearance = clearance;
    }
    public boolean canFit(int height){
        return height<=this.clearance;
    }
    public abstract RoomLocation getUnderLocation();
    @Override
    public boolean equals(Object obj){
        if (this==obj){return true;}
        if (obj == null|| getClass()!=obj.getClass()){return false;}
        Furniture other = (Furniture) obj;
        return this.id==other.id;
    }
    @Override
    public int hashCode(){return id;}
    @Override
    public String toString(){
        return ("Предмет мебели: " + getClass().getSimpleName() + ", просвет: " + clearance);
    }
}
