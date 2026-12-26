package environment;

public final class Trash {
    private final int id;
    private final Position position;
    public Trash(int id, Position position){
        this.id = id;
        this.position = position;
    }
    public Position getPosition(){return position;}
    @Override
    public boolean equals(Object obj){
        if (this==obj){return true;}
        if (obj == null|| getClass()!=obj.getClass()){return false;}
        Trash other = (Trash) obj;
        return this.id==other.id;
    }
    @Override
    public int hashCode(){return id;}
    @Override
    public String toString(){
        return ("Мусор №" + id + ", положение: " + position);
    }
}
