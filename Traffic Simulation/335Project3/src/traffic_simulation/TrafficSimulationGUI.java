package traffic_simulation;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TrafficSimulationGUI extends JFrame {
    private JPanel controlPanel;
    private JButton startButton, pauseButton, stopButton, continueButton, addCarButton, addIntersectionButton;
    private JLabel timeLabel, carStatusLabel;
    private Timer timer;
    private int elapsedTime = 0;

    private TrafficLight[] trafficLights;
    private Car[] cars;
    private JPanel displayPanel;
    private java.util.List<JLabel> intersectionLabels;

    public TrafficSimulationGUI() {
        setTitle("Traffic Simulation");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        controlPanel = new JPanel();
        startButton = new JButton("Start");
        pauseButton = new JButton("Pause");
        stopButton = new JButton("Stop");
        continueButton = new JButton("Continue");
        addCarButton = new JButton("Add Car");
        addIntersectionButton = new JButton("Add Intersection");

        controlPanel.add(startButton);
        controlPanel.add(pauseButton);
        controlPanel.add(stopButton);
        controlPanel.add(continueButton);
        controlPanel.add(addCarButton);
        controlPanel.add(addIntersectionButton);

        timeLabel = new JLabel("Time: 0s");
        carStatusLabel = new JLabel("<html>Car Status:<br></html>");

        displayPanel = new JPanel();
        displayPanel.setLayout(new GridLayout(5, 1));
        displayPanel.add(timeLabel);
        displayPanel.add(carStatusLabel);

        add(controlPanel, BorderLayout.SOUTH);
        add(displayPanel, BorderLayout.CENTER);

        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                elapsedTime++;
                timeLabel.setText("Time: " + elapsedTime + "s");
                updateSimulation();
            }
        });

        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                timer.start();
            }
        });

        pauseButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                timer.stop();
            }
        });

        stopButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                timer.stop();
                elapsedTime = 0;
                timeLabel.setText("Time: 0s");
            }
        });

        continueButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                timer.start();
            }
        });

        addCarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addCar(15); // Adding a car with speed 15 m/s as an example
            }
        });

        addIntersectionButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addIntersection();
            }
        });

        intersectionLabels = new java.util.ArrayList<>();
        initializeSimulation();
    }

    private void initializeSimulation() {
        trafficLights = new TrafficLight[3];
        for (int i = 0; i < 3; i++) {
            trafficLights[i] = new TrafficLight(i + 1);
            JLabel intersectionLabel = new JLabel("Intersection " + (i + 1) + ": " + trafficLights[i].getState());
            intersectionLabels.add(intersectionLabel);
            displayPanel.add(intersectionLabel, displayPanel.getComponentCount() - 1);
        }

        cars = new Car[3];
        for (int i = 0; i < 3; i++) {
            cars[i] = new Car(i + 1, 10 + i * 5); // Speed between 10 to 20 m/s
        }
        revalidate();
        repaint();
    }

    private void updateSimulation() {
        for (TrafficLight light : trafficLights) {
            light.changeState();
        }

        for (Car car : cars) {
            car.updatePosition();
        }

        for (int i = 0; i < trafficLights.length; i++) {
            intersectionLabels.get(i).setText("Intersection " + (i + 1) + ": " + trafficLights[i].getState());
        }

        StringBuilder carStatus = new StringBuilder("<html>Car Status:<br>");
        for (Car car : cars) {
            carStatus.append("Car ").append(car.getId())
                     .append(": (").append(car.getPositionX()).append(", ").append(car.getPositionY()).append(") at ")
                     .append(car.getSpeed()).append(" m/s<br>");
        }
        carStatus.append("</html>");
        carStatusLabel.setText(carStatus.toString());
    }

    private void addCar(double speed) {
        Car[] newCars = new Car[cars.length + 1];
        System.arraycopy(cars, 0, newCars, 0, cars.length);
        newCars[cars.length] = new Car(cars.length + 1, speed);
        cars = newCars;
    }

    private void addIntersection() {
        TrafficLight[] newLights = new TrafficLight[trafficLights.length + 1];
        System.arraycopy(trafficLights, 0, newLights, 0, trafficLights.length);
        newLights[trafficLights.length] = new TrafficLight(trafficLights.length + 1);
        trafficLights = newLights;

        JLabel newLabel = new JLabel("Intersection " + trafficLights.length + ": " + newLights[newLights.length - 1].getState());
        intersectionLabels.add(newLabel);
        displayPanel.add(newLabel, displayPanel.getComponentCount() - 1);
        displayPanel.setLayout(new GridLayout(displayPanel.getComponentCount(), 1));

        revalidate();
        repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new TrafficSimulationGUI().setVisible(true);
            }
        });
    }
}

class TrafficLight {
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

class Car {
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

