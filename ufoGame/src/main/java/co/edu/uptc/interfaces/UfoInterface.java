package co.edu.uptc.interfaces;

import java.awt.Point;
import java.util.ArrayList;

import co.edu.uptc.pojos.Ufo;

public interface UfoInterface {

    public interface Presenter {

        // who set the void??       

        public void setModel(Model model); 

        public void setView(View view);

        public void newUfo(Ufo ufo); //model

        public void repaintView(); //model, but maybe its posible that the view has its own process

        public void actualizeUfo(ArrayList<Ufo> list); //model

        public boolean contains(Ufo ufo, Point point); //view

        public void clearUfoPath(Ufo ufo); //view

        public void addToUfoPath(Ufo ufo, Point point); //view

        public void pathPoints(Point currentPoint, Point lastPoint, Ufo ufo); //view

        public int[] outData();//ALREDYYY DONEEEE

        public void init(); //view

        public void infoLabels(int crashed, int flying, int score); //model 3 

        public void changeSpeed(Ufo ufo, char speed); //view 2

        public void setGame(int[] seleccion); //ALREDY DONEEEEEE

        public void initGameOver(); //model, could be cool send to every player their own total
    }

    public interface Model{

        public void setPresenter(Presenter presenter);

        public void forGame();

        public boolean contains(Ufo ufo, Point point);

        public void clearUfoPath(Ufo ufo);

        public void addToUfoPath(Ufo ufo, Point point);

        public void pathPoints(Point currentPoint, Point lastPoint, Ufo ufo);

        public void changeSpeed(Ufo ufo, char speed);

        public void setGame(int[] seleccion);

        public void init();
    }

    public interface View{

        public void setPresenter(Presenter presenter);

        public void run();

        public void newUfo(Ufo ufo);

        public void repaintView();

        public void actualizeUfo(ArrayList<Ufo> list);

        public int[] outData();

        public void infoLabels(int crashed, int flying, int score);

        public void initGameOver();
    }

}
