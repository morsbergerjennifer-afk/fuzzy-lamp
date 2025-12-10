import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class ShapeDrawer {
    private Map<String, Shape> shapes;

    public ShapeDrawer() {
        shapes = new HashMap<>();
        shapes.put("Circle", new Circle());
        shapes.put("Rectangle", new Rectangle());
        shapes.put("Square", new Square());
        shapes.put("Triangle", new Triangle());
        shapes.put("Torus", new Torus());
        shapes.put("Sphere", new Sphere());
        shapes.put("Cube", new Cube());
        shapes.put("Cone", new Cone());
        shapes.put("Cylinder", new Cylinder());
    }

    public Shape getShape(String shapeType) {
        return shapes.get(shapeType);
    }

    interface Shape {
        void draw(Graphics2D g, String parameters);
    }

    static class Circle implements Shape {
        public void draw(Graphics2D g, String parameters) {
            try {
                int radius = Integer.parseInt(parameters);
                g.drawOval(100, 100, radius * 2, radius * 2);
            } catch (NumberFormatException e) {
                System.out.println("Invalid parameter for Circle. Please provide a single integer for radius.");
            }
        }
    }

    static class Rectangle implements Shape {
        public void draw(Graphics2D g, String parameters) {
            try {
                String[] params = parameters.split(",");
                int width = Integer.parseInt(params[0]);
                int height = Integer.parseInt(params[1]);
                g.drawRect(100, 100, width, height);
            } catch (Exception e) {
                System.out.println("Invalid parameters for Rectangle. Please provide width and height separated by a comma.");
            }
        }
    }

    static class Square implements Shape {
        public void draw(Graphics2D g, String parameters) {
            try {
                int side = Integer.parseInt(parameters);
                g.drawRect(100, 100, side, side);
            } catch (NumberFormatException e) {
                System.out.println("Invalid parameter for Square. Please provide a single integer for side length.");
            }
        }
    }

    static class Triangle implements Shape {
        public void draw(Graphics2D g, String parameters) {
            try {
                int side = Integer.parseInt(parameters);
                int[] xPoints = {100, 100 + side, 100 + (side / 2)};
                int[] yPoints = {100, 100, 100 - (int) (side * Math.sqrt(3) / 2)};
                g.drawPolygon(xPoints, yPoints, 3);
            } catch (NumberFormatException e) {
                System.out.println("Invalid parameter for Triangle. Please provide a single integer for side length.");
            }
        }
    }

    static class Torus implements Shape {
        public void draw(Graphics2D g, String parameters) {
            try {
                String[] params = parameters.split(",");
                if (params.length != 2) {
                    throw new IllegalArgumentException("Torus requires two parameters: outer radius, inner radius");
                }
                int outerRadius = Integer.parseInt(params[0]);
                int innerRadius = Integer.parseInt(params[1]);
                g.drawOval(100 - outerRadius, 100 - outerRadius, outerRadius * 2, outerRadius * 2);
                g.drawOval(100 - innerRadius, 100 - innerRadius, innerRadius * 2, innerRadius * 2);
            } catch (Exception e) {
                System.out.println("Invalid parameters for Torus. Please provide outer radius and inner radius separated by a comma.");
            }
        }
    }

    static class Sphere implements Shape {
        public void draw(Graphics2D g, String parameters) {
            try {
                int radius = Integer.parseInt(parameters);
                g.drawOval(100, 100, radius * 2, radius * 2);
                g.drawOval(100, 100 + radius / 2, radius * 2, radius);
                g.drawOval(100 + radius / 2, 100, radius, radius * 2);
            } catch (NumberFormatException e) {
                System.out.println("Invalid parameter for Sphere. Please provide a single integer for radius.");
            }
        }
    }

    static class Cube implements Shape {
        public void draw(Graphics2D g, String parameters) {
            try {
                int side = Integer.parseInt(parameters);
                int x = 100, y = 100;
                int[] xPoints = {x, x + side, x + side, x};
                int[] yPoints = {y, y, y + side, y + side};
                g.drawPolygon(xPoints, yPoints, 4);
                g.drawPolygon(new int[]{x + side / 2, x + side + side / 2, x + side + side / 2, x + side / 2},
                              new int[]{y - side / 2, y - side / 2, y + side - side / 2, y + side - side / 2}, 4);
                g.drawLine(x, y, x + side / 2, y - side / 2);
                g.drawLine(x + side, y, x + side + side / 2, y - side / 2);
                g.drawLine(x, y + side, x + side / 2, y + side - side / 2);
                g.drawLine(x + side, y + side, x + side + side / 2, y + side - side / 2);
            } catch (NumberFormatException e) {
                System.out.println("Invalid parameter for Cube. Please provide a single integer for side length.");
            }
        }
    }

    static class Cone implements Shape {
        public void draw(Graphics2D g, String parameters) {
            try {
                String[] params = parameters.split(",");
                if (params.length != 2) {
                    throw new IllegalArgumentException("Cone requires two parameters: radius, height");
                }
                int radius = Integer.parseInt(params[0]);
                int height = Integer.parseInt(params[1]);
                int x = 100, y = 100;
                int[] xPoints = {x, x + radius * 2, x + radius};
                int[] yPoints = {y + height, y + height, y};
                g.drawPolygon(xPoints, yPoints, 3);
                g.drawOval(x, y + height, radius * 2, radius);
            } catch (Exception e) {
                System.out.println("Invalid parameters for Cone. Please provide radius and height separated by a comma.");
            }
        }
    }

    static class Cylinder implements Shape {
        public void draw(Graphics2D g, String parameters) {
            try {
                String[] params = parameters.split(",");
                if (params.length != 2) {
                    throw new IllegalArgumentException("Cylinder requires two parameters: radius, height");
                }
                int radius = Integer.parseInt(params[0]);
                int height = Integer.parseInt(params[1]);
                int x = 100, y = 100;
                g.drawOval(x, y, radius * 2, radius);
                g.drawOval(x, y + height, radius * 2, radius);
                g.drawLine(x, y + radius / 2, x, y + height + radius / 2);
                g.drawLine(x + radius * 2, y + radius / 2, x + radius * 2, y + height + radius / 2);
            } catch (Exception e) {
                System.out.println("Invalid parameters for Cylinder. Please provide radius and height separated by a comma.");
            }
        }
    }
}

