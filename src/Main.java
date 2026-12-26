import actors.*;
import java.util.Random;
import furniture.*;
import exceptions.*;
import environment.*;
public class Main{
    public static void main(String[] args){
        //создаем комнату
        Room room1 = new Room(1, "Спальня");
        Room room2 = new Room(2,"Гостиная");
        Random random = new Random();
        Bed bed;
        try {
            bed = new Bed(1, random.nextInt(10, 20));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            bed = new Bed(1, 15);
        }
        Table table;
        try {
            table = new Table(2, random.nextInt(13, 30));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            table = new Table(2, 13);
        }
        room1.addFurniture(bed);
        room2.addFurniture(table);
        Door door = new Door(1,room1,room2);
        if(Math.random()<0.5){door.open();}
        RoomLocation[] bedroomLocations = {
                RoomLocation.FLOOR,
                RoomLocation.NEAR_BED,
                RoomLocation.UNDER_BED
        };
        RoomLocation[] bigroomLocations = {
                RoomLocation.FLOOR,
                RoomLocation.UNDER_TABLE
        };
        //раскидываем мусор по комнате
        int trash1 = random.nextInt(3,10);
        int trash2 = random.nextInt(3,7);
        for (int i = 0; i<trash1; i++){
            Position position = new Position(room1,bedroomLocations[random.nextInt(bedroomLocations.length)]);
            Trash trash = new Trash(i,position);
            room1.addTrash(trash);
        }
        for (int i =0; i<trash2;i++){
            Position position = new Position(room2,bigroomLocations[random.nextInt(bigroomLocations.length)]);
            Trash trash = new Trash(trash1+i,position);
            room2.addTrash(trash);
        }
        Person person = new Person(1,"Пестренький", PersonState.SLEEPING, new Position(room1,RoomLocation.ON_BED));
        CleaningMachine machine;
        try {
            machine = new CleaningMachine(1, random.nextInt(5, 17), random.nextInt(20,101),
                    random.nextInt(7, 38), new Position(room1, RoomLocation.FLOOR));
        } catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
            machine = new CleaningMachine(1,12,75,13,
                    new Position(room1, RoomLocation.FLOOR));
        }
        // приступаем к реализации сценария
        machine.clean();
        machine.move(new Position(room1,RoomLocation.NEAR_BED));
        machine.clean();
        if (machine.getCharge() >= 5) {
            if (bed.canFit(machine.getHeight())) {
                machine.move(new Position(room1, bed.getUnderLocation()));
                machine.clean();
            } else {
                System.out.println("Машинка попыталась пролезть под кровать, но оказалась слишком высокой.");
            }
        }
        if (machine.getCharge()>0){
            machine.makeNoise();
            person.reactToNoise();
            if (machine.getPosition().location() == bed.getUnderLocation()) {
                machine.move(new Position(room1, RoomLocation.NEAR_BED));
            }
            if (machine.getPosition().location() == RoomLocation.NEAR_BED) {
                person.reactToMachine();
                person.hideInBed();
            }
        }
        machine.move(new Position(room1, RoomLocation.AT_DOOR));
        if(machine.getPosition().location()==RoomLocation.AT_DOOR && machine.getCharge()>0) {
            machine.whistle(door);
            try {
                machine.passThrough(door);
                if (machine.getPosition().room() == room2 && person.getState() == PersonState.AWAKE_CALM) {
                    person.move(new Position(room2, RoomLocation.AT_DOOR));
                    System.out.println("Заинтересованный Пестренький последовал за машинкой.");
                }
            } catch (DoorClosedException e) {
                System.out.println(e.getMessage());
                System.out.println("Машинка осталась в спальне и принялась ездить кругами.");
                while (machine.getCharge() >= 5) {
                    machine.move(new Position(room1, RoomLocation.FLOOR));
                    machine.move(new Position(room1, RoomLocation.NEAR_BED));
                    machine.move(new Position(room1, RoomLocation.AT_DOOR));
                }
                System.out.println("Машинка остановилась: заряда для дальнейшего движения недостаточно.");
            }
            if (machine.getPosition().room()==room2){
                machine.move(new Position(room2, RoomLocation.FLOOR));
                machine.clean();
                if (machine.getCharge() >= 5) {
                    if (table.canFit(machine.getHeight())) {
                        machine.move(new Position(room2, table.getUnderLocation()));
                        machine.clean();
                    } else {
                        System.out.println("Машинка не смогла протиснуться под стол.");
                    }
                }
            }
        }
        if (machine.getCharge() < 5 && machine.getCharge() > 0) {
            System.out.println("Заряда аккумулятора недостаточно для дальнейшего движения.");
        }
        System.out.println("\n===== ИТОГИ УБОРКИ =====");

        System.out.println("Состояние персонажа:");
        System.out.println(person);
        System.out.println("Состояние уборочной машины:");
        System.out.println(machine);

        System.out.println("Состояние комнат:");
        System.out.println(room1 + (room1.isClean() ? " — чисто" : " — остался мусор"));
        System.out.println(room2 + (room2.isClean() ? " — чисто" : " — остался мусор"));

        System.out.println("Всего мусора: " + (trash1 + trash2));
        System.out.println("Собрано мусора: " + machine.getCollectedTrash());
        System.out.println("Осталось мусора: " +
                (trash1 + trash2 - machine.getCollectedTrash()));

        System.out.println(door);}
}
