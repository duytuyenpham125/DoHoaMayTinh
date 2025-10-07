package Drawing;
import javax.swing.*;
import java.awt.*;

public class BresCirclebyGPT extends JPanel {
	 private int centerX = 200;
	    private int centerY = 200;
	    private int radius = 100;

	    @Override
	    protected void paintComponent(Graphics g) {
	        super.paintComponent(g);
	        drawCircle(g, centerX, centerY, radius);
	    }

	    private void drawCircle(Graphics g, int xc, int yc, int r) {
	        int x = 0;
	        int y = r;
	        int d = 3 - 2 * r;

	        drawCirclePoints(g, xc, yc, x, y);

	        while (y >= x) {
	            x++;

	            if (d > 0) {
	                y--;
	                d = d + 4 * (x - y) + 10;
	            } else {
	                d = d + 4 * x + 6;
	            }

	            drawCirclePoints(g, xc, yc, x, y);
	        }
	    }

	    private void drawCirclePoints(Graphics g, int xc, int yc, int x, int y) {
	        putPixel(g, xc + x, yc + y);
	        putPixel(g, xc - x, yc + y);
	        putPixel(g, xc + x, yc - y);
	        putPixel(g, xc - x, yc - y);
	        putPixel(g, xc + y, yc + x);
	        putPixel(g, xc - y, yc + x);
	        putPixel(g, xc + y, yc - x);
	        putPixel(g, xc - y, yc - x);
	    }

	    private void putPixel(Graphics g, int x, int y) {
	        g.fillRect(x, y, 1, 1); // Draw a single pixel
	    }
	public static void main(String[] args) {
		JFrame frame = new JFrame("Bresenham Circle Drawing");
		BresCirclebyGPT panel = new BresCirclebyGPT();

        frame.add(panel);
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

	}

}
