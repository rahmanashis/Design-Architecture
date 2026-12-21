package design_patterns.structural.decorator.hoteRoomlExample;

import week_1.structural.decorator.hoteRoomlExample.BasicRoom;

public class Main {
    public static void main(String[] args) {
        design.Room room = new BasicRoom();
        System.out.println("Cost of Basic Room: " + room.getCost());
        System.out.println("Description of Basic Room: " + room.getDescription());

        room = new ExtraBedRoom(room);
        System.out.println("Cost of Extra Bed Room: " + room.getCost());
        System.out.println("Description of Extra Bed Room: " + room.getDescription());

        room= new BreakfastRoom(room);
        System.out.println("Cost of Breakfast Room: " + room.getCost());
        System.out.println("Description of Breakfast Room: " + room.getDescription());

        room = new MiniBarRoom(room);
        System.out.println("Cost of Mini Bar Room: " + room.getCost());
        System.out.println("Description of Mini Bar Room: " + room.getDescription());

    }
}
