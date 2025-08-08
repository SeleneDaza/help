package co.edu.uptc.views.UfoView;

import javax.swing.*;

import co.edu.uptc.pojos.Ufo;
import co.edu.uptc.utilities.PropertiesService;
import co.edu.uptc.utilities.SoundPlayer;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class GamePanel extends JPanel implements MouseListener, MouseMotionListener, KeyListener {

    private InfoPanel infoPanel;
    private boolean drawingRoute;
    private UfoMainView mainView;
    private Ufo selectedUfo;
    private Timer fadeTimer;
    private float lineOpacity;
    private ArrayList<Ufo> ufos;
    private ArrayList<Point> pathPoints;
    private Image backgroundImage;
    private PropertiesService ps;
    private SoundPlayer soundPlayer;
    private int circleCenterX = 443;
    private int circleCenterY = 302;
    private int ellipseWidth = 138;
    private int ellipseHeight = 130; 
    private String ufoPath;
    private static final int MIN_DISTANCE = 15;
    
    public GamePanel(UfoMainView mainview){
        this.mainView = mainview;
        addMouseListener(this);
        addMouseMotionListener(this);
        setLayout(null);
        setFocusable(true);
        addKeyListener(this);
        requestFocusInWindow();
        initPanel();
    }

    private void initPanel(){
        ufos = new ArrayList<>();
        pathPoints = new ArrayList<>();
        fadeTimer = new Timer(50, e -> fadeLine());
        ps = new PropertiesService();
        backgroundImage = new ImageIcon(ps.getKeyValue("backPath")).getImage();
        ufoPath = "ufoOne";
    }


    public void startMusic(){
        soundPlayer = new SoundPlayer(ps.getKeyValue("song"));
        new Thread(() -> soundPlayer.play()).start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        Graphics2D g2d = (Graphics2D) g;
        g2d.setStroke(new BasicStroke(2));
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
    
        g.setColor(Color.YELLOW);
        g.drawOval(circleCenterX - ellipseWidth / 2, circleCenterY - ellipseHeight / 2, ellipseWidth, ellipseHeight);    

        ufosComponents(g, g2d);
    }

    private void ufosComponents(Graphics g, Graphics2D g2d){
        ArrayList<Ufo> ufosCopy = new ArrayList<>(ufos); 
        for (Ufo ufo : ufosCopy) {
            paintUfos(g, ufo.getX(), ufo.getY());
        }

        if (infoPanel.checkBox()) {
            paintPath(g2d,ufosCopy);
        }
    }

    public void infoLabels(int crashed, int flying, int score){
        infoPanel.infoLabels(crashed, flying, score);
    }

    public void actualizeUfo(ArrayList<Ufo> list){
        ufos.clear();
        ufos.addAll(list);
    }

    public void addUfo(Ufo newovni){
        ufos.add(newovni);
    }

    private void paintUfos(Graphics g,int ufoX,int ufoY){
        if (ps.getKeyValue(ufoPath) != null) {
            g.drawImage(new ImageIcon(ps.getKeyValue(ufoPath)).getImage(), ufoX, ufoY, 40, 40, null);
        } else {
            g.setColor(Color.RED);
            g.fillOval(ufoX, ufoY, 40, 40);
        }
    }

    private void paintPath(Graphics2D g2d, ArrayList<Ufo> ufosCopy){
        for (Ufo ufo : ufosCopy) {
            ArrayList<Point> points = ufo.getPathPoints();
            if (points.size() > 1) {
                drawSmoothPath(g2d, points);
            }
        }

        if (drawingRoute && pathPoints.size() > 1) {
            drawSmoothPath(g2d, pathPoints); 
        } else if (lineOpacity > 0) {
            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, lineOpacity));
            drawSmoothPath(g2d, pathPoints); 
        }
    }

    private void drawSmoothPath(Graphics2D g2d, ArrayList<Point> points) {
        g2d.setColor(Color.WHITE);
        float[] dashPattern = { 10f, 5f };
        g2d.setStroke(new BasicStroke(2, BasicStroke.CAP_ROUND, BasicStroke.JOIN_BEVEL, 0, dashPattern, 0));

        for (int i = 0; i < points.size() - 1; i++) {
            Point p1 = points.get(i);
            Point p2 = points.get(i + 1);
            if (p1!=null && p2!= null) {
                g2d.drawLine(p1.x, p1.y, p2.x, p2.y);
            }
        }
    }

    private void fadeLine() {
        lineOpacity -= 0.05f;
        if (lineOpacity <= 0) {
            lineOpacity = 0;
            fadeTimer.stop();
        }
        repaint();
    }

    public void initInfoPanel(int widht, int height){
        infoPanel = new InfoPanel(widht, height);
        infoPanel.addHierarchyListener(e -> {
            if ((e.getChangeFlags() & HierarchyEvent.SHOWING_CHANGED) != 0 && infoPanel.isShowing()) {
                infoPanel.requestFocusInWindow();
            }
        });
        infoPanel.setVisible(false);
    }

    public void setVisibleInfoPanel(boolean visible){
        infoPanel.setVisible(visible);
    }

    public void setSettingsInfo(int speed, int time){
        infoPanel.initSettingInfo(speed,time);
    }

    public void setToSelected(Point startPoint){
        // mainView.getPresenter().clearUfoPath(selectedUfo);
        pathPoints.clear(); 

        pathPoints.add(startPoint);
        // mainView.getPresenter().addToUfoPath(selectedUfo, startPoint); 
        drawingRoute = true; 
        lineOpacity = 1.0f;  
    }
    
    @Override
    public void mousePressed(MouseEvent e) {
        for (Ufo ufo : ufos) {
            Rectangle ufoBounds = new Rectangle(ufo.getX(), ufo.getY(), 40, 40);
            if (ufoBounds.contains(e.getPoint())) { 
                selectedUfo = ufo; 
                Point startPoint = e.getPoint();
                setToSelected(startPoint);
                break;
            }
        }
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (drawingRoute && selectedUfo != null) {
            Point currentPoint = e.getPoint();

            if (pathPoints.isEmpty() || 
                currentPoint.distance(pathPoints.get(pathPoints.size() - 1)) > MIN_DISTANCE) {

                Point lastPoint = pathPoints.get(pathPoints.size() - 1);
                // mainView.getPresenter().pathPoints(currentPoint, lastPoint, selectedUfo);
                pathPoints.add(currentPoint);
            }
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        drawingRoute = false;
        fadeTimer.start();
        repaint();
    }

    public int[] outData(){
        int[] data = {getWidth(),getHeight(),circleCenterX, circleCenterY-2, ellipseWidth, ellipseHeight+4};
        return data;
    }

    @Override
    public void mouseMoved(MouseEvent arg0) {
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
        if ( !infoPanel.isVisible()&& e.getKeyChar()=='q') {
            infoPanel.setVisible(true);
        }else{
            infoPanel.setVisible(false);
        }
    }

    @Override   
    public void keyPressed(KeyEvent e) {
        if (selectedUfo!=null) {
            if (e.getKeyCode()==37) {
                // mainView.getPresenter().changeSpeed(selectedUfo, '-');
            }
            if (e.getKeyCode()==39) {
                // mainView.getPresenter().changeSpeed(selectedUfo, '+');
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    public void setUfoPath(String path){
        ufoPath = path;
    }
}