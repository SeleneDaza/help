package co.edu.uptc.presenters;

import co.edu.uptc.interfaces.UfoInterface;
import co.edu.uptc.models.UfoManager;
import co.edu.uptc.views.UfoView.UfoMainView;

public class Runner {
    
    private UfoInterface.Presenter presenter;
    private UfoInterface.Model model;
    private UfoInterface.View view;

    public void makeMVP(){
        presenter = new UfoPresenter();
        model = UfoManager.getInstance();
        view = new UfoMainView();

        presenter.setModel(model);
        presenter.setView(view);
        model.setPresenter(presenter);
        view.setPresenter(presenter);
    }

    public void run(){
        this.makeMVP();
        view.run();
        model.forGame();
    }
}
