package co.edu.uptc.presenters;

import java.awt.Point;
import java.util.ArrayList;

import co.edu.uptc.interfaces.UfoInterface;
import co.edu.uptc.pojos.Ufo;

public class UfoPresenter implements UfoInterface.Presenter{

    private UfoInterface.Model model;
    private UfoInterface.View view;

    @Override
    public void setModel(UfoInterface.Model model) {
        this.model = model;
    }

    @Override
    public void setView(UfoInterface.View view) {
        this.view = view;
    }

    @Override
    public void newUfo(Ufo ufo) {
        view.newUfo(ufo);
    }

    @Override
    public void repaintView() {
        view.repaintView();
    }

    @Override
    public void actualizeUfo(ArrayList<Ufo> list) {
        view.actualizeUfo(list);
    }

    @Override
    public boolean contains(Ufo ufo, Point point) {
        return model.contains(ufo, point);
    }

    @Override
    public void clearUfoPath(Ufo ufo) {
        model.clearUfoPath(ufo);
    }

    @Override
    public void addToUfoPath(Ufo ufo, Point point) {
        model.addToUfoPath(ufo, point);
    }

    @Override
    public void pathPoints(Point currentPoint, Point lastPoint, Ufo ufo){
        model.pathPoints(currentPoint, lastPoint, ufo);
    }

    @Override
    public int[] outData() {
        return view.outData();
    }

    @Override
    public void init() {
        model.init();
    }

    @Override
    public void infoLabels(int crashed, int flying, int score) {
        view.infoLabels(crashed, flying, score);
    }

    @Override
    public void initGameOver() {
        view.initGameOver();
    }

    @Override
    public void changeSpeed(Ufo ufo, char speed) {
        model.changeSpeed(ufo, speed);
    }

    @Override
    public void setGame(int[] seleccion) {
        model.setGame(seleccion);
    }
}