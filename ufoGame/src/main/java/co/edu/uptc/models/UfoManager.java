package co.edu.uptc.models;

import java.awt.Point;
import java.util.ArrayList;
import java.util.Iterator;

import co.edu.uptc.interfaces.UfoInterface;
import co.edu.uptc.pojos.Ufo;
import co.edu.uptc.utilities.UtilThread;

public class UfoManager implements UfoInterface.Model {

    private UfoInterface.Presenter presenter;
    private static UfoManager instance;
    private ArrayList<UfoData> ufos;
    private ArrayList<Point> pathPoints;
    private Thread thread;
    private Thread add;
    private int maxUfo;
    private int speed;
    private int timeUfo;
    private int width;
    private int height;
    private int circleCenterX;
    private int circleCenterY;
    private int circleWidth;
    private int circleHeight;
    private int crashedUfo;
    private int flyingUfo;
    private int scoreUfo;
    private static final int MIN_DISTANCE = 15;

    public static UfoManager getInstance() {
        if (instance == null) {
            instance = new UfoManager();
        }
        return instance;
    }

    public UfoManager() {
        ufos = new ArrayList<>();
    }

    public void forGame() {
        pathPoints = new ArrayList<>();
        initParameter();
        initSeleccions();
    }

    @Override
    public void init() {
        thread = new Thread(()-> {
            while (true) {
                moveUfo();  
                checkGame();
                cloneMetods();
                getScore();
                presenter.repaintView();
                UtilThread.sleep(50);
            }
        });
        thread.start();
        addThread();
    }

    private void cloneMetods(){
        try {
            checkCollisions();
            actualizeUfo();
        } catch (CloneNotSupportedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    private void addThread(){
        add = new Thread(() -> {
            try {
                addUfoPeriodically();
            } catch (CloneNotSupportedException e) {
                e.printStackTrace();
            }
        });
        add.start();
    }

    private void initParameter() {
        int[] data = presenter.outData();
        width = data[0];
        height = data[1];
        circleCenterX = data[2];
        circleCenterY = data[3];
        circleWidth = data[4];
        circleHeight = data[5];
        crashedUfo = 0;
        flyingUfo = 0;
        scoreUfo = 0;
    }

    private void initSeleccions() {
        maxUfo = 10;
        speed = 3;
        timeUfo = 1000;
    }

    private void checkCollisions() throws CloneNotSupportedException {
        for (int i = 0; i < ufos.size(); i++) {
            for (int j = i + 1; j < ufos.size(); j++) {
                UfoData ufo1 = ufos.get(i);
                UfoData ufo2 = ufos.get(j);
                if (ufo1.distanceTo(ufo2) < 20) {
                    ufos.remove(j);
                    ufos.remove(i);
                    crashedUfo += 2;
                    presenter.actualizeUfo(getOvniListClone());
                    return;
                }
            }
        }
    }

    private void checkGame() {
        if ((crashedUfo + scoreUfo) == maxUfo) {
            presenter.initGameOver();
            crashedUfo = 0;
            flyingUfo = 0;
            scoreUfo = 0;
        }
    }

    public void addUfoPeriodically() throws CloneNotSupportedException {
        for (int i = 0; i < maxUfo; i++) {
            UtilThread.sleep(timeUfo);
            Ufo newUfo = new Ufo("UfoData" + (ufos.size() + 1), getRandomPosition(), getRandomPosition(), speed);
            UfoData ufoData = new UfoData(newUfo);
            ufos.add(ufoData);
            presenter.newUfo(newUfo.getClone());
        }
    }

    private void actualizeUfo() throws CloneNotSupportedException {
        ArrayList<Ufo> info = new ArrayList<Ufo>();
        for (int i = 0; i < ufos.size(); i++) {
            info.add(ufos.get(i).getUfo().getClone());
        }
        presenter.actualizeUfo(info);
    }

    private synchronized void moveUfo() {
        java.util.Iterator<UfoData> iterator = ufos.iterator();
        flyingUfo = ufos.size();

        while (iterator.hasNext()) {
            UfoData ufo = iterator.next();
            direccion(ufo);
            inGame(ufo, iterator);
        }
    }

    private void direccion(UfoData ufo){
        if (!ufo.getPathPoints().isEmpty()) {
            Point nextPoint = ufo.getPathPoints().get(0);
            ufo.moveTowards(nextPoint);
            if (ufo.isAtPosition(nextPoint)) {
                ufo.getPathPoints().remove(0);
                if (ufo.getPathPoints().isEmpty()) {
                    ufo.setCurrentAngle(ufo.getCurrentAngle());
                }
            }
        } else {
            ufo.continueInDirection();
        }
    }

    private void inGame(UfoData ufo, Iterator<UfoData> iterator){
        if (ufo.isOutOfBounds(width, height)) {
            crashedUfo++;
            iterator.remove();
        }
        if (ufo.isInPlace(circleCenterX, circleCenterY, circleWidth, circleHeight)) {
            scoreUfo++;
            iterator.remove();
        }
    }
    
    private int getRandomPosition() {
        return (int) (Math.random() * 600);
    }

    private void getScore() {
        presenter.infoLabels(crashedUfo, flyingUfo, scoreUfo);
    }

    @Override
    public void setPresenter(UfoInterface.Presenter presenter) {
        this.presenter = presenter;
    }

    @Override
    public boolean contains(Ufo ufo, Point point) {
        int posicion = findUfo(ufo);
        return ufos.get(posicion).contains(point);
    }

    public int findUfo(Ufo ufo) {
        int found = 0;
        for (int i = 0; i < ufos.size(); i++) {
            if (ufo.getName() == ufos.get(i).getUfo().getName()) {
                found = i;
            }
        }
        return found;
    }

    private ArrayList<Ufo> getOvniListClone() throws CloneNotSupportedException {
        ArrayList<Ufo> clonedList = new ArrayList<>();
        for (UfoData ufoData : ufos) {
            clonedList.add(ufoData.getUfo().getClone());
        }
        return clonedList;
    }

    @Override
    public void clearUfoPath(Ufo ufo) {
        int posicion = findUfo(ufo);
        ufos.get(posicion).clearPath();
    }

    @Override
    public void addToUfoPath(Ufo ufo, Point point) {
        int posicion = findUfo(ufo);
        ufos.get(posicion).addToPath(point);
    }

    @Override
    public void pathPoints(Point currentPoint, Point lastPoint, Ufo ufo) {
        int posicion = findUfo(ufo);
        if (ufos.get(posicion) != null) {
            double dx = currentPoint.x - lastPoint.x;
            double dy = currentPoint.y - lastPoint.y;
            double distance = Math.sqrt(dx * dx + dy * dy);
            int numSteps = (int) (distance / MIN_DISTANCE);
    
            allPath(dx, dy, numSteps, posicion, lastPoint);

            pathPoints.add(currentPoint);
            ufos.get(posicion).addToPath(currentPoint);
        }
    }

    private void allPath(double dx, double dy, int numSteps, int posicion, Point lastPoint){
        for (int i = 1; i <= numSteps; i++) {
            int x = (int) (lastPoint.x + (dx * i / numSteps));
            int y = (int) (lastPoint.y + (dy * i / numSteps));
            Point intermediatePoint = new Point(x, y);
            pathPoints.add(intermediatePoint);
            ufos.get(posicion).addToPath(intermediatePoint);
        }
    }

    @Override
    public void changeSpeed(Ufo ufo, char speed) {
        if (findUfo(ufo) >= 0 && ufos.size()>0) {
            UfoData selectedUfo = ufos.get(findUfo(ufo));
            if (speed == '+') {
                selectedUfo.adjustSpeed(1);
            } else if (speed == '-') {
                selectedUfo.adjustSpeed(-1);
            }
        }
    }

    @Override
    public void setGame(int[] seleccion) {
        maxUfo = seleccion[1];
        timeUfo = seleccion[2];
        speed = seleccion[3];
    }

}
