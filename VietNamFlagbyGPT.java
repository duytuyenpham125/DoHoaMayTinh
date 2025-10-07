package Drawing;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.Path2D;
public class VietNamFlagbyGPT extends JPanel {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final int WIDTH = 600;
    private static final int HEIGHT = 600;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // Coordinates of the top-left and bottom-right of the square
        int x0 = 200, y0 = 200;
        int w = 600,h=400;

        // Calculate other points
        // Draw four sides of the square
        // Fixed by Potj
        drawLine(g, x0, y0, x0+w, y0); // Top
        drawLine(g, x0+w, y0, x0+w, y0+h); // Right
        drawLine(g, x0+w, y0+h, x0, y0+h); // Bottom
        drawLine(g, x0, y0+h, x0, y0); // Left
        g.setColor(Color.RED);// Tô màu nền cho hình cn
        g.fillRect(x0, y0, w, h);
        drawStar((Graphics2D) g, 500, 400, 100, 40, 5);
    }

    // Bresenham's line drawing algorithm
    private void drawLine(Graphics g, int x0, int y0, int x1, int y1) {
        int dx = Math.abs(x1 - x0);
        int dy = Math.abs(y1 - y0);
        int sx = x0 < x1 ? 1 : -1;
        int sy = y0 < y1 ? 1 : -1;
        int err = dx - dy;

        while (true) {
            g.drawLine(x0, y0, x0, y0); // Draw pixel

            if (x0 == x1 && y0 == y1) break;

            int e2 = 2 * err;
            if (e2 > -dy) {
                err -= dy;
                x0 += sx;
            }
            if (e2 < dx) {
                err += dx;
                y0 += sy;
            }
        }
    }
    private void drawStar(Graphics2D g, int centerX, int centerY, int outerRadius, int innerRadius, int numPoints) {
        double angle = Math.PI / numPoints;
		//double angle = (36*Math.PI) / 180;
        Path2D star = new Path2D.Double();
        for (int i = 0; i < 2 * numPoints; i++) {
            double r = (i % 2 == 0) ? outerRadius : innerRadius;
            double x = centerX + r * Math.sin(i * angle);
            double y = centerY - r * Math.cos(i * angle);

            if (i == 0) {
                star.moveTo(x, y);
            } else {
                star.lineTo(x, y);
            }
        }
        star.closePath();

        g.setColor(Color.YELLOW);
        g.fill(star);
        g.setColor(Color.BLACK);
        g.draw(star);
    }
	public static void main(String[] args) {
		JFrame frame = new JFrame("VietNameFlagbyGPT");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.add(new VietNamFlagbyGPT());
        frame.setVisible(true);
	}

}

