package co.edu.uptc.pojos;

import java.util.ArrayList;
import java.util.Random;

import lombok.Getter;
import lombok.Setter;

import java.awt.Point;

@Getter
@Setter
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

}
