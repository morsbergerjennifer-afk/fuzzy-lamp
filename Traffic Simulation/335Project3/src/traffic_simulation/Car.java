package traffic_simulation;

public class Car {
    private int id;
    private double speed; // in meters per second
    private double positionX; // in meters
    private double positionY;

    public Car(int id, double speed) {
        this.id = id;
        this.speed = speed;
        this.positionX = 0;
        this.positionY = 0;
    }

    public void updatePosition() {
        this.positionX += speed; // Assuming the car moves along X-axis
    }

    public int getId() {
        return id;
    }

    public double getPositionX() {
        return positionX;
    }

    public double getPositionY() {
        return positionY;
    }

    public double getSpeed() {
        return speed;
    }
}
