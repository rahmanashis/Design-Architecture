package design_patterns.structural.decorator.hoteRoomlExample;

import week_1.structural.decorator.hoteRoomlExample.Room;-pattern.decorator.hoteRoomlExample.Room;

public class Main {
    public static void main(String[] args) {
        Room room = new BasicRoom();
        System.out.println("Cost of Basic Room: " + room.getCost());
        System.out.println("Description of Basic Room: " + room.getDescription());

        room = new ExtraBedRoom(room);
        System.out.println("Cost of Extra Bed Room: " + room.getCost());
        System.out.println("Description of Extra Bed Room: " + room.getDescription());

        room= new SeaViewRoom(room);
        System.out.println("Cost of Sea View Room: " + room.getCost());
        System.out.println("Description of Sea View Room: " + room.getDescription());

        room = new MiniBarRoom(room);
        System.out.println("Cost of Mini Bar Room: " + room.getCost());
        System.out.println("Description of Mini Bar Room: " + room.getDescription());

        design.Room extraBedRoom = new design_patterns.structural.decorator.hoteRoomlExample.ExtraBedRoom(basicRoom);
        System.out.println("Description: " + extraBedRoom.getDescription());
        System.out.println("Cost: " + extraBedRoom.getCost());
    }
}
