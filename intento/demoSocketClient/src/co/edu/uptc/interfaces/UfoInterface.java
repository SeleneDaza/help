package co.edu.uptc.interfaces;

import java.util.ArrayList;

public interface UfoInterface {
    
    public interface model{
        public void setPresenter(UfoInterface.presenter presenter);
        public void getCoordenadas(int[] coordenadas);

    }

    public interface presenter{
        public void setModel(UfoInterface.model model);
        public void setView(UfoInterface.view view);
        public void getCoordenadas(int[] coordenadas);
        public void recievedPoints(ArrayList<int[]> points);
    }

    public interface view{
        public void setPresenter(UfoInterface.presenter presenter);
        public void recievedPoints(ArrayList<int[]> points);
        public void run();
    }
}
