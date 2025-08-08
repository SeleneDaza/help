package co.edu.uptc.presenters;

import java.util.ArrayList;

import co.edu.uptc.interfaces.UfoInterface;

public class Presenter implements UfoInterface.presenter{

    UfoInterface.view view;
    UfoInterface.model model;

    @Override
    public void getCoordenadas(int[] coordenadas) {
        model.getCoordenadas(coordenadas);
    }

    @Override
    public void setModel(co.edu.uptc.interfaces.UfoInterface.model model) {
        this.model = model;
    }

    @Override
    public void setView(co.edu.uptc.interfaces.UfoInterface.view view) {
        this.view = view;
    }

    @Override
    public void recievedPoints(ArrayList<int[]> points) {
        view.recievedPoints(points);
    }
    
}
