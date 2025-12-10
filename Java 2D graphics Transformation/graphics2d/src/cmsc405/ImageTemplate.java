package cmsc405;

import java.awt.Color;
import java.awt.image.BufferedImage;

public class ImageTemplate {
    private final static int IMGSIZEX = 25;
    private final static int IMGSIZEY = 25;

    public static int[][] letterA = new int[IMGSIZEX][IMGSIZEY];
    public static int[][] number5 = new int[IMGSIZEX][IMGSIZEY];
    public static int[][] crossShape = new int[IMGSIZEX][IMGSIZEY];

    static {
        for (int y = 0; y < IMGSIZEY; y++) {
            for (int x = 0; x < IMGSIZEX; x++) {
                if ((y < 5 && x > 7 && x < 17) || (x == 7 || x == 17) && y > 4 || (y == 12 && x >= 7 && x <= 17)) {
                    letterA[x][y] = 1; // Red
                } else {
                    letterA[x][y] = 0;
                }
            }
        }

        for (int y = 0; y < IMGSIZEY; y++) {
            for (int x = 0; x < IMGSIZEX; x++) {
                if ((y < 5 && x > 5 && x < 20) || (x == 5 && y < 12) || (y == 12 && x > 5 && x < 20)
                        || (x == 20 && y > 12 && y < 20) || (y > 20 && y < 24 && x > 5 && x < 20)) {
                    number5[x][y] = 2; // Green
                } else {
                    number5[x][y] = 0;
                }
            }
        }

        for (int y = 0; y < IMGSIZEY; y++) {
            for (int x = 0; x < IMGSIZEX; x++) {
                if (x == IMGSIZEX / 2 || y == IMGSIZEY / 2) {
                    crossShape[x][y] = 3; // Yellow
                } else {
                    crossShape[x][y] = 0;
                }
            }
        }
    }

    public BufferedImage getImage(int[][] data) {
        BufferedImage image = new BufferedImage(IMGSIZEX, IMGSIZEY, BufferedImage.TYPE_INT_RGB);
        for (int x = 0; x < IMGSIZEX; x++) {
            for (int y = 0; y < IMGSIZEY; y++) {
                int colorValue = data[x][y];
                int pixelColor;
                switch (colorValue) {
                    case 1:
                        pixelColor = Color.RED.getRGB();
                        break;
                    case 2:
                        pixelColor = Color.GREEN.getRGB();
                        break;
                    case 3:
                        pixelColor = Color.YELLOW.getRGB();
                        break;
                    default:
                        pixelColor = Color.WHITE.getRGB();
                        break;
                }
                image.setRGB(x, y, pixelColor);
            }
        }
        return image;
    }
}
