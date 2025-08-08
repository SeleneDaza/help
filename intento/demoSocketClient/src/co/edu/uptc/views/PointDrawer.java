package co.edu.uptc.views;

import javax.swing.*;

import co.edu.uptc.interfaces.UfoInterface;
import co.edu.uptc.interfaces.UfoInterface.presenter;

import java.awt.event.*;
import java.util.ArrayList;

public class PointDrawer extends JFrame implements UfoInterface.view {

    private DrawPanel drawPanel;
    private UfoInterface.presenter presenter;

    public PointDrawer() {
        setTitle("Añadir puntos rojos");
        setSize(400, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        drawPanel = new DrawPanel();
        add(drawPanel);

        // Agregar MouseListener al panel
        drawPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                drawPanel.addPoint(e.getX(), e.getY());
                int[] coordenadasMouse = { e.getX(), e.getY() };
                presenter.getCoordenadas(coordenadasMouse); // Notificar al servidor
            }
        });

    }

    @Override
    public void setPresenter(presenter presenter) {
        this.presenter = presenter;
    }

    @Override
    public void recievedPoints(ArrayList<int[]> points) {
        SwingUtilities.invokeLater(() -> {
            drawPanel.clearPoints();
            for (int[] point : points) {
                drawPanel.addPoint(point[0], point[1]);
            }
        });
    }

    //IGNOREEEEEEEE
    @Override
    public void run() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'run'");
    }

}
