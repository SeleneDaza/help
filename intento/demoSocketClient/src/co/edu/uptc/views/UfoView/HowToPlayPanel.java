package co.edu.uptc.views.UfoView;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

import co.edu.uptc.utilities.DesignButton;
import co.edu.uptc.utilities.PropertiesService;
import co.edu.uptc.views.GlobalView;

public class HowToPlayPanel extends JDialog{

    private JLabel title;
    private JTextArea indications;
    private JLabel imagLabel;
    private DesignButton comeBack;
    private PropertiesService ps;
    
    public HowToPlayPanel(){
        ps = new PropertiesService();
        setSize(700,550);
        setLocationRelativeTo(null);
        setUndecorated(true);
        setLayout(null);
        initComponents();
        initButtons();
        initIndications();
        initImage();
    }

    public void initIndications(){
        indications.setText("  En este juego, tu objetivo es lograr que la mayor cantidad de ovnis lleguen al gato, evitando colisiones o pérdidas en el camino.\n" +
            "  Controles:\n" +
            "  - 'G': Activa las opciones durante el juego.\n" +
            "  - Flechas: Selecciona un ovni y usa las flechas hacia arriba y hacia abajo para aumentar o reducir su velocidad.\n\n" +
            "  Mover Drones:\n" +
            "  - Para guiar un ovni hacia el gato, selecciona y traza una ruta con el cursor.\n" +
            "  - Los ovnis seguirán la ruta trazada punto por punto.\n" +
            "  - Al terminar la ruta, el ovni continuará en línea recta en el último ángulo que marcó la trayectoria trazada.\n\n" +
            "  Puntuación:\n" +
            "  - Obtendrás un punto cada vez que un ovni llegue al gato.\n" +
            "  - Los ovnis que colisionen entre sí o salgan de la pantalla se considerarán \"perdidos\".\n\n" +
            "  Consejos:\n" +
            "  - Controla la velocidad de cada ovni con las flechas para ajustar su ritmo en función de la estrategia.\n\n");
    }

    public void initComponents(){
        title =  new JLabel("¿CÓMO JUGAR?");
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setFont(GlobalView.TITLE_FONT);
        title.setBounds(150, 2, 400, 100);
        add(title);

        indications = new JTextArea();
        indications.setFont(GlobalView.TEXT_FONT_SMALL);
        indications.setEditable(false);
        indications.setBackground(GlobalView.CLEAR_COLOR);
        indications.setBounds(getBounds());
        indications.setBounds(15, 90, 660, 380);
        add(indications);
    }

    private void initButtons(){
        comeBack = new DesignButton("Volver");
        comeBack.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }       
        });
        comeBack.setFont(GlobalView.BUTTON_FONT);
        add(comeBack);
        comeBack.setBounds(250, 450, 150, 50);
    }

    private void initImage(){
        imagLabel =  new JLabel();
        imagLabel.setBounds(320, 380, 400, 200);
        imagLabel.setIcon(resizeImageIcon(ps.getKeyValue("howToPlayCat"),300,200));
        add(imagLabel);
    }

    private static ImageIcon resizeImageIcon(String imagePath, int width, int height) {
        ImageIcon icon = new ImageIcon(imagePath);
        Image image = icon.getImage(); 
        Image scaledImage = image.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImage); 
    }
}