package design_patterns.structural.decorator.hoteRoomlExample;

public abstract class RoomDecorator implements design.Room {
    protected design.Room room;

    public RoomDecorator(design.Room room) {
        this.room = room;
    }

    @Override
    public String getDescription() {
        return room.getDescription();
    }

    @Override
    public double getCost() {
        return room.getCost();
    }

}
