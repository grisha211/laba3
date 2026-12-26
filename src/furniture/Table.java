package furniture;

import environment.RoomLocation;

public final class Table extends Furniture {
    public Table(int id, int clearance){
        super(id, clearance);
    }
    @Override
    public RoomLocation getUnderLocation(){
        return RoomLocation.UNDER_TABLE;
    }
}
