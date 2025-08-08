package co.edu.uptc.pojos;

import java.util.ArrayList;
import java.util.Random;
import java.awt.Point;

public class Ufo implements Cloneable {
    private String name;
    private int x, y;
    private double speed;
    private ArrayList<Point> pathPoints;
    private double currentAngle;
    private int maxSpeed;

    public Ufo(String name, int x, int y, float speed) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.pathPoints = new ArrayList<>();
        Random random = new Random();
        this.currentAngle = random.nextDouble() * 360;
        maxSpeed = 15;
    }

    public void addToPath(Point point) {
        pathPoints.add(point);
    }

    public void clearPath() {
        pathPoints.clear();
    }

    @SuppressWarnings("unchecked")
    public Ufo getClone() throws CloneNotSupportedException {
        Ufo aux = (Ufo) this.clone();
        aux.pathPoints = (ArrayList<Point>) pathPoints.clone();
        return aux;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public ArrayList<Point> getPathPoints() {
        return pathPoints;
    }

    public void setPathPoints(ArrayList<Point> pathPoints) {
        this.pathPoints = pathPoints;
    }

    public double getCurrentAngle() {
        return currentAngle;
    }

    public void setCurrentAngle(double currentAngle) {
        this.currentAngle = currentAngle;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }

    public void setMaxSpeed(int maxSpeed) {
        this.maxSpeed = maxSpeed;
    }

    

}
