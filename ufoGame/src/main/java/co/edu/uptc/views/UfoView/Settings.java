package co.edu.uptc.views.UfoView;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;

import co.edu.uptc.utilities.CustomSpinner;
import co.edu.uptc.utilities.DesignButton;
import co.edu.uptc.utilities.PropertiesService;
import co.edu.uptc.views.GlobalView;

public class Settings extends JDialog implements ActionListener {

    private JLabel title;
    private JLabel ufo;
    private JLabel time;
    private JLabel speed;
    private DesignButton returnButton;
    private CustomSpinner ufoTotal;
    private CustomSpinner timeSpinner;
    private CustomSpinner speedSpinner;
    private PropertiesService ps;
    private String selectedUfo;
    private JButton ufoOne;
    private JButton ufoTwo;
    private JButton ufoThree;

    public Settings() {
        selectedUfo = "ufoOne";
        ps = new PropertiesService();
        setSize(400, 500);
        setLocationRelativeTo(null);
        setUndecorated(true);
        setLayout(null);
        initLabels();
        setLabels();
        initButtons();
        spiners();
        initUfoOneButton();
        initUfoTwoButton();
        initUfoThreeButton();
    }

    public void initButtons() {
        returnButton = new DesignButton("Volver");
        returnButton.setBounds(30, 420, 160, 40);
        returnButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }

        });
        add(returnButton);
    }

    public void initLabels() {
        title = new JLabel("Configuración");

        ufo = new JLabel("Número de Ovnis");

        speed = new JLabel("Velocidad de los Ovnis");

        time = new JLabel("Tiempo entre Ovines");
    }

    public void setLabels() {
        title.setFont(GlobalView.TITLE_FONT);
        title.setBounds(75, 5, 500, 50);
        add(title);
        ufo.setFont(GlobalView.TEXT_FONT_MEDIUM);
        ufo.setBounds(15, 200, 300, 50);
        add(ufo);
        speed.setFont(GlobalView.TEXT_FONT_MEDIUM);
        speed.setBounds(15, 250, 300, 50);
        add(speed);
        time.setFont(GlobalView.TEXT_FONT_MEDIUM);
        time.setBounds(15, 300, 300, 50);
        add(time);
    }

    public void spiners() {
        int[] ufoNumber = { 10, 20, 30, 40, 50, 60, 70, 80, 90, 100 };
        ufoTotal = new CustomSpinner(ufoNumber, 30, 100);
        ufoTotal.setBounds(230, 210, 160, 30);
        add(ufoTotal);

        int[] times = { 1000, 2000, 3000, 4000, 5000, 6000, 7000, 8000, 9000, 10000 };
        timeSpinner = new CustomSpinner(times, 30, 100);
        timeSpinner.setBounds(230, 310, 160, 30);
        add(timeSpinner);

        int[] speeds = { 3, 4, 5, 6, 7, 8, 9, 10 };
        speedSpinner = new CustomSpinner(speeds, 30, 100);
        speedSpinner.setBounds(230, 260, 160, 30);
        add(speedSpinner);
    }

    private void initUfoOneButton() {
        ufoOne = new JButton();
        ufoOne.setActionCommand("1");
        ImageIcon icon = new ImageIcon(ps.getKeyValue("ufoOne"));
        Image img = icon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        ufoOne.setIcon(new ImageIcon(img));
        ufoOne.setBounds(80, 90, 80, 80);
        ufoOne.addActionListener(this);
        add(ufoOne);
    }

    private void initUfoTwoButton() {
        ufoTwo = new JButton();
        ufoTwo.setActionCommand("2");
        ImageIcon icon = new ImageIcon(ps.getKeyValue("ufoTwo"));
        Image img = icon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        ufoTwo.setIcon(new ImageIcon(img));
        ufoTwo.setBounds(170, 90, 80, 80);
        ufoTwo.addActionListener(this);
        add(ufoTwo);
    }

    private void initUfoThreeButton() {
        ufoThree = new JButton();
        ufoThree.setActionCommand("3");
        ImageIcon icon = new ImageIcon(ps.getKeyValue("ufoThree"));
        Image img = icon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        ufoThree.setIcon(new ImageIcon(img));
        ufoThree.setBounds(260, 90, 80, 80);
        ufoThree.addActionListener(this);
        add(ufoThree);
    }

    public int[] getSelection() {
        int[] seleccion = new int[4];
        seleccion[1] = ufoTotal.getCurrentIndex();
        seleccion[2] = timeSpinner.getCurrentIndex();
        seleccion[3] = speedSpinner.getCurrentIndex();

        return seleccion;
    }

    public String ufo() {
        return selectedUfo;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "1":
                selectedUfo = "ufoOne";
                break;
            case "2":
                selectedUfo = "ufoTwo";
                break;
            case "3":
                selectedUfo = "ufoThree";
                break;
            default:
                break;
        }
    }
}