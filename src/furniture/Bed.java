package furniture;

import environment.RoomLocation;

public final class Bed extends Furniture {
    public Bed(int id, int clearance){
        super(id, clearance);
    }
    @Override
    public RoomLocation getUnderLocation(){
        return RoomLocation.UNDER_BED;
    }
}
