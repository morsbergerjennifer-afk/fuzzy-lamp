package traffic_simulation;

public class TrafficLight {
    private String state;
    private int intersectionId;

    public TrafficLight(int intersectionId) {
        this.intersectionId = intersectionId;
        this.state = "Red";
    }

    public String getState() {
        return state;
    }

    public void changeState() {
        switch (state) {
            case "Red":
                state = "Green";
                break;
            case "Green":
                state = "Yellow";
                break;
            case "Yellow":
                state = "Red";
                break;
        }
    }
}
