package design_patterns.structural.decorator.hoteRoomlExample;le;

public class MiniBarRoom extends RoomDecorator {
    public MiniBarRoom(Room room) {
        super(room);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Mini Bar";
    }

    @Override
    public double getCost() {
        return super.getCost() + 500.0;
    }
}
