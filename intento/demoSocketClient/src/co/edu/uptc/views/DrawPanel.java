package co.edu.uptc.views;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import java.util.ArrayList;

import javax.swing.JPanel;

class DrawPanel extends JPanel {
    private ArrayList<Point> points; // Lista de puntos a dibujar

    public DrawPanel() {
        points = new ArrayList<>();
    }

    // Método para añadir un punto y repintar el panel
    public void addPoint(int x, int y) {
        points.add(new Point(x, y));
        repaint(); // Redibuja el panel
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Dibujar todos los puntos
        g.setColor(Color.RED);
        for (Point point : points) {
            g.fillOval(point.x - 5, point.y - 5, 10, 10); // Dibujar un círculo de 10x10
        }
    }

    public void clearPoints() {
        points.clear();
        repaint();
    }

}
