package Drawing;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.Path2D;

public class BresStarbyGPT extends JPanel {
	@Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawStar((Graphics2D) g, 400, 400, 100, 40, 5);  // Center (200,200), outer radius 100, inner radius 40, 5 points
    }

    private void drawStar(Graphics2D g, int centerX, int centerY, int outerRadius, int innerRadius, int numPoints) {
        double angle = Math.PI / numPoints;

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

        g.setColor(Color.BLUE);
        g.fill(star);
        g.setColor(Color.BLACK);
        g.draw(star);
    }
	public static void main(String[] args) {
		JFrame frame = new JFrame("Star Drawing");
		BresStarbyGPT panel = new BresStarbyGPT();

        frame.add(panel);
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

	}

}
