package cmsc405;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import javax.swing.*;

public class CMSC405Project1 extends JPanel {
    private int frameNumber = 0;
    private long elapsedTimeMillis;
    private float pixelSize;
    private final ImageTemplate imageTemplate = new ImageTemplate();
    private final BufferedImage[] images = {
        imageTemplate.getImage(imageTemplate.letterA),
        imageTemplate.getImage(imageTemplate.number5),
        imageTemplate.getImage(imageTemplate.crossShape)
    };

    public static void main(String[] args) {
        JFrame window = new JFrame("Java 2D Transformations - CMSC405 Project");
        final CMSC405Project1 panel = new CMSC405Project1();
        window.setContentPane(panel);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.pack();
        window.setResizable(false);
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        window.setLocation((screen.width - window.getWidth()) / 2, (screen.height - window.getHeight()) / 2);
        window.setVisible(true);

        Timer animationTimer = new Timer(1500, new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                if (panel.frameNumber > 4) {
                    panel.frameNumber = 0;
                } else {
                    panel.frameNumber++;
                }
                panel.elapsedTimeMillis = System.currentTimeMillis();
                panel.repaint();
            }
        });
        animationTimer.start();
    }

    public CMSC405Project1() {
        setPreferredSize(new Dimension(800, 600));
    }

    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setPaint(Color.WHITE);
        g2.fillRect(0, 0, getWidth(), getHeight());
        applyWindowToViewportTransformation(g2, -100, 100, -75, 75, true);

        AffineTransform savedTransform = g2.getTransform();

        for (int i = 0; i < images.length; i++) {
            BufferedImage img = images[i];
            g2.setTransform(savedTransform);
            g2.translate(-60 + (i * 60), 0);

            switch (frameNumber) {
                case 1:
                    g2.translate(-5, 7);
                    break;
                case 2:
                    g2.translate(-5, 7);
                    g2.rotate(-Math.PI / 4); // 45 degrees CCW
                    break;
                case 3:
                    g2.translate(-5, 7);
                    g2.rotate(-Math.PI / 4);
                    g2.rotate(Math.PI / 2); // 90 degrees CW
                    break;
                case 4:
                    g2.translate(-5, 7);
                    g2.rotate(-Math.PI / 4);
                    g2.rotate(Math.PI / 2);
                    g2.scale(2.0, 0.5);
                    break;
                default:
                    break;
            }
            g2.drawImage(img, 0, 0, this);
        }
        g2.setTransform(savedTransform);
    }

    private void applyWindowToViewportTransformation(Graphics2D g2,
            double left, double right, double bottom, double top,
            boolean preserveAspect) {
        int width = getWidth();
        int height = getHeight();
        if (preserveAspect) {
            double displayAspect = Math.abs((double) height / width);
            double requestedAspect = Math.abs((bottom - top) / (right - left));
            if (displayAspect > requestedAspect) {
                double excess = (bottom - top) * (displayAspect / requestedAspect - 1);
                bottom += excess / 2;
                top -= excess / 2;
            } else if (displayAspect < requestedAspect) {
                double excess = (right - left) * (requestedAspect / displayAspect - 1);
                right += excess / 2;
                left -= excess / 2;
            }
        }
        g2.scale(width / (right - left), height / (bottom - top));
        g2.translate(-left, -top);
        double pixelWidth = Math.abs((right - left) / width);
        double pixelHeight = Math.abs((bottom - top) / height);
        pixelSize = (float) Math.max(pixelWidth, pixelHeight);
    }
}
