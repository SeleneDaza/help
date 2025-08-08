package co.edu.uptc.views.UfoView;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.HierarchyEvent;
import java.util.ArrayList;

import co.edu.uptc.interfaces.UfoInterface;
import co.edu.uptc.pojos.Ufo;
import co.edu.uptc.utilities.DesignButton;
import co.edu.uptc.utilities.PropertiesService;

public class UfoMainView extends JFrame implements UfoInterface.view{

    private UfoInterface.presenter presenter;
    private Container contentJPanel;
    private JPanel menuPanel;
    private GamePanel gamePanel;
    private GameOver gameOver;
    private Settings settings;
    private JDialog howToPlay;
    private JButton startButton;
    private JButton settingsButton;
    private JButton howToPlayButton;
    private JButton toMenu;
    private JButton playAgain;
    private JButton exitButton;
    private DesignButton changes;
    private ImageIcon icon;
    private PropertiesService ps;

    @Override
    public void run() {
        setVisible(true);
    }

    public UfoMainView(){
        initView();
        initPanels();
        initButtons();
        menuButtons();
        initIcon();
    }

    public void initView(){
        setSize(1000,600);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setTitle("Caza Lunar");
    }

    public void initPanels(){
        contentJPanel = new JPanel(new CardLayout());
        add(contentJPanel);

        menuPanel = new MenuPanel();
        contentJPanel.add(menuPanel, "menu");

        gamePanel = new GamePanel(this);
        gamePanel.addHierarchyListener(e -> {
            if ((e.getChangeFlags() & HierarchyEvent.SHOWING_CHANGED) != 0 && gamePanel.isShowing()) {
                gamePanel.requestFocusInWindow();
            }
        });
        gamePanel.initInfoPanel(getLocation().x, getLocation().y);
        contentJPanel.add(gamePanel, "game");
    }

    // @Override
    // public void initGameOver(){
    //     gameOver = new GameOver(); 
    //     gameOver.setVisible(true);
    //     initDialogButtons();
    //     gamePanel.setVisibleInfoPanel(false);
    // }

    public void initButtons(){
        startButton = new DesignButton("Iniciar");
        startButton.addActionListener((e -> {
            showPanel("game");
            // presenter.init();
            gamePanel.setVisibleInfoPanel(true);
            gamePanel.setSettingsInfo(data()[0],data()[1]);
            gamePanel.startMusic();
        }));
        settingsButton = new DesignButton("Configuración");
        settingsButton.addActionListener((e -> {
            settings = new Settings();
            initSettings();
            settings.setVisible(true);
        }));
        exitButton = new DesignButton("Salir");
        exitButton.addActionListener((e -> {
            System.exit(0); 
        }));
        howToPlayButton = new DesignButton("¿Cómo Jugar?");
        howToPlayButton.addActionListener((e -> {
            howToPlay = new HowToPlayPanel();
            howToPlay.setVisible(true);
        }));
    }

    public void initDialogButtons(){
        toMenu = new DesignButton("Volver");
        toMenu.setBounds(50, 280, 200, 50);
        toMenu.addActionListener((e -> {
            showPanel("menu");
            gameOver.dispose();
        }));
        gameOver.add(toMenu);

        playAgain = new DesignButton("Jugar De Nuevo");
        playAgain.setBounds(280, 280, 230, 50);
        playAgain.addActionListener((e -> {
            showPanel("game");
            gameOver.dispose();
            // presenter.init();
            gamePanel.setVisibleInfoPanel(true);
        }));
        gameOver.add(playAgain);
    }

    private void initIcon(){
        ps = new PropertiesService();
        icon = new ImageIcon(ps.getKeyValue("logoCat"));
        setIconImage(icon.getImage());
    }

    private void menuButtons(){
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 50, 20));

        buttonPanel.add(startButton);
        buttonPanel.add(settingsButton);
        buttonPanel.add(howToPlayButton);
        buttonPanel.add(exitButton);

        buttonPanel.setOpaque(false);
        menuPanel.add(buttonPanel, BorderLayout.SOUTH);
    }

    public void initSettings(){
        changes = new DesignButton("Guardar");
        changes.setBounds(220, 420, 150, 40);
        settings.add(changes);

        changes.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // presenter.setGame(settings.getSelection());
                gamePanel.setUfoPath(settings.ufo());
                gamePanel.setSettingsInfo(settings.getSelection()[3],settings.getSelection()[2]);
                settings.setVisible(false);
            }   
        });
    }   

    public int[] data(){
        int[] data = new int[2];
        data[0] = 3;
        data[1] = 1000;
        return data;
    }
    // @Override
    // public void newUfo(Ufo ufo) {
    //     gamePanel.addUfo(ufo);
    // }

    private void showPanel(String panelName) {
        CardLayout cardLayout = (CardLayout) contentJPanel.getLayout();
        cardLayout.show(contentJPanel, panelName);
    }

    @Override
    public void setPresenter(UfoInterface.presenter presenter) {
        this.presenter = presenter;
    }

    public UfoInterface.presenter getPresenter() {
        return presenter;
    }

    @Override
    public void recievedPoints(ArrayList<int[]> points) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'recievedPoints'");
    }

    // @Override
    // public void repaintView() {
    //     gamePanel.repaint();
    // }

    // @Override
    // public void actualizeUfo(ArrayList<Ufo> list) {
    //     gamePanel.actualizeUfo(list);
    // }

    // @Override
    // public int[] outData() {
    //     return gamePanel.outData();
    // }

    // @Override
    // public void infoLabels(int crashed, int flying, int score) {
    //     gamePanel.infoLabels(crashed,flying,score);
    // }
}