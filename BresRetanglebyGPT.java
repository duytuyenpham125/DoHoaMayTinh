package Drawing;
import javax.swing.*;
import java.awt.*;
public class BresRetanglebyGPT  extends JPanel {
    /**	
     * MSSV
	 * HoTen
	 * Tên Đề
	 */
	private static final long serialVersionUID = 1L;
	// Size of the window
    private static final int WIDTH = 600;
    private static final int HEIGHT = 600;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Coordinates of the top-left and bottom-right of the square
        int x0 = 200, y0 = 200;
        int w = 200,h=300;

        // Calculate other points
        // Draw four sides of the square
        // Fixed by Potj
        drawLine(g, x0, y0, x0+w, y0); // Top
        drawLine(g, x0+w, y0, x0+w, y0+h); // Right
        drawLine(g, x0+w, y0+h, x0, y0+h); // Bottom
        drawLine(g, x0, y0+h, x0, y0); // Left
        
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

    // Main method to create the window
    public static void main(String[] args) {
        JFrame frame = new JFrame("Bresenham Retangle");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.add(new BresRetanglebyGPT());
        frame.setVisible(true);
    }

}
