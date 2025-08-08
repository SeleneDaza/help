package co.edu.uptc.presenters;

import co.edu.uptc.interfaces.UfoInterface;
import co.edu.uptc.interfaces.UfoInterface;
import co.edu.uptc.models.Client;
import co.edu.uptc.views.UfoView.UfoMainView;

public class Runner {

    private UfoInterface.presenter presenter;
    private UfoInterface.model model;
    private UfoInterface.view view;
    
    public Runner(){
        model = new Client();
        view = new UfoMainView();
        presenter = new Presenter();
        presenter.setModel(model);
        presenter.setView(view);
        view.setPresenter(presenter);
        model.setPresenter(presenter);
    }

    public void run(){
        view.run();
    }
}
