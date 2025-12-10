import javax.swing.*;
import java.awt.*;

public class ShapeChooser extends JFrame {
    private JComboBox<String> shapeList;
    private JTextField parameterField;
    private JButton submitButton;
    private ShapeDrawer shapeDrawer;

    public ShapeChooser() {
        super("Choose Shape");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        shapeDrawer = new ShapeDrawer();

        // Initialize shape list with options
        String[] shapes = {"Circle", "Rectangle", "Square", "Triangle", "Torus", "Sphere", "Cube", "Cone", "Cylinder"};
        shapeList = new JComboBox<>(shapes);

        // Initialize parameter input field
        parameterField = new JTextField(10);

        // Initialize submit button
        submitButton = new JButton("Draw");
        submitButton.addActionListener(e -> drawShape());

        // Add components to layout
        JPanel panel = new JPanel();
        panel.add(new JLabel("Shape:"));
        panel.add(shapeList);
        panel.add(new JLabel("Parameter:"));
        panel.add(parameterField);
        panel.add(submitButton);

        getContentPane().add(panel, BorderLayout.NORTH);
        pack();
        setSize(800, 600);
        setVisible(true);
    }

    private void drawShape() {
        String shapeType = (String) shapeList.getSelectedItem();
        String parameter = parameterField.getText();

        ShapeDrawer.Shape shape = shapeDrawer.getShape(shapeType);
        if (shape != null) {
            Graphics2D g = (Graphics2D) getGraphics();
            shape.draw(g, parameter);
        }
    }

    public static void main(String[] args) {
        new ShapeChooser();
    }
}
