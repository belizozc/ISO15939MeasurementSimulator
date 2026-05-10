import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class RadarChartPanel extends JPanel {

    private ArrayList<String> names;
    private ArrayList<Double> scores;

    public RadarChartPanel(ArrayList<String> names, ArrayList<Double> scores) {
        this.names = names;
        this.scores = scores;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (names == null || scores == null || names.size() == 0) {
            return;
        }

        Graphics2D g2 = (Graphics2D) g;

        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;
        int radius = Math.min(getWidth(), getHeight()) / 3;

        int n = scores.size();

        int[] xPoints = new int[n];
        int[] yPoints = new int[n];

        for (int i = 0; i < n; i++) {
            double angle = 2 * Math.PI * i / n - Math.PI / 2;

            int axisX = centerX + (int) (Math.cos(angle) * radius);
            int axisY = centerY + (int) (Math.sin(angle) * radius);

            g2.setColor(Color.LIGHT_GRAY);
            g2.drawLine(centerX, centerY, axisX, axisY);

            double scoreRatio = scores.get(i) / 5.0;

            xPoints[i] = centerX + (int) (Math.cos(angle) * radius * scoreRatio);
            yPoints[i] = centerY + (int) (Math.sin(angle) * radius * scoreRatio);

            g2.setColor(Color.BLACK);
            g2.drawString(names.get(i), axisX, axisY);
        }

        g2.setColor(new Color(100, 150, 255, 120));
        g2.fillPolygon(xPoints, yPoints, n);

        g2.setColor(Color.BLUE);
        g2.drawPolygon(xPoints, yPoints, n);
    }
}