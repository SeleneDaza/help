package co.edu.uptc.models;

import lombok.Getter;
import lombok.Setter;
import java.awt.Point;
import java.awt.Rectangle;
import java.util.List;

import co.edu.uptc.pojos.Ufo;

@Getter
@Setter
public class UfoData {

    private Ufo ufo;

    public UfoData(Ufo ufo) {
        this.ufo = ufo;
    }

    public boolean isInPlace(int centerX, int centerY, int width, int height) {
        return Math.pow(ufo.getX() - centerX, 2) + Math.pow(ufo.getY() - centerY, 2) <= Math.pow(height/2, 2);
    }

    public void continueInDirection() {
        ufo.setX((int) (ufo.getX() + Math.cos(ufo.getCurrentAngle()) * ufo.getSpeed()));
        ufo.setY((int) (ufo.getY() + Math.sin(ufo.getCurrentAngle()) * ufo.getSpeed()));
    }

    public void moveTowards(Point target) {
        double distance = Math.hypot(target.x - ufo.getX(), target.y - ufo.getY());

        if (distance < ufo.getSpeed()) {
            ufo.setX(target.x);
            ufo.setY(target.y);
        } else {
            ufo.setCurrentAngle(Math.atan2(target.y - ufo.getY(), target.x - ufo.getX()));
            ufo.setX((int) (ufo.getX() + Math.cos(ufo.getCurrentAngle()) * ufo.getSpeed()));
            ufo.setY((int) (ufo.getY() + Math.sin(ufo.getCurrentAngle()) * ufo.getSpeed()));
        }
    }

    public boolean isAtPosition(Point point) {
        return Math.abs(ufo.getX() - point.x) < 5 && Math.abs(ufo.getY() - point.y) < 5;
    }

    public boolean isOutOfBounds(int width, int height) {
        return ufo.getX() < 0 || ufo.getX() > width || ufo.getY() < 0 || ufo.getY() > height;
    }

    public boolean contains(Point p) {
        return new Rectangle(ufo.getX(), ufo.getY(), 20, 20).contains(p);
    }

    public double distanceTo(UfoData other) {
        return Math.hypot(other.getUfo().getX() - ufo.getX(), other.getUfo().getY() - ufo.getY());
    }

    public void addToPath(Point point) {
        ufo.addToPath(point);
    }

    public void clearPath() {
        ufo.clearPath();
    }

    public List<Point> getPathPoints() {
        return ufo.getPathPoints();
    }

    public double getCurrentAngle() {
        return ufo.getCurrentAngle();
    }

    public String getName() {
        return ufo.getName();
    }

    public int getX() {
        return ufo.getX();
    }

    public int getY() {
        return ufo.getY();
    }

    public void setCurrentAngle(double angle) {
        ufo.setCurrentAngle(angle);
    }

    public void setName(String name) {
        ufo.setName(name);
    }

    public void setX(int x) {
        ufo.setX(x);
    }

    public void setY(int y) {
        ufo.setY(y);
    }

    public void adjustSpeed(int delta) {
        double newSpeed = ufo.getSpeed() + delta;
        ufo.setSpeed(Math.max(1, Math.min(12, newSpeed)));
    }

    public double getSpeed() {
        return ufo.getSpeed();
    }

    public void setSpeed(double speed) {
        ufo.setSpeed(speed);
    }
}