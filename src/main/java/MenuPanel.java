import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class MenuPanel extends JPanel {
    private Window w;
    private final JComboBox<Class> classComboBox;
    private final JButton showClassButton;
    private final JButton createClassButton;
    private final JButton quitButton;
    private ArrayList<Class> classes ;

    public MenuPanel(Window w) {
        super();
        this.w = w;
        this.classes = new ArrayList<>();
        this.refreshList();

        setLayout(new GridBagLayout());
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(10, 10, 24, 10);

        // 1. Titre en haut, centré et gras
        JLabel titleLabel = new JLabel("Générateur de plan de classe", SwingConstants.CENTER);
        titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD, 24f));
        add(titleLabel, gbc);

        // 2. Menu déroulant + bouton "Afficher classe"
        JPanel selectionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        classComboBox = new JComboBox<Class>();
        classComboBox.setPreferredSize(new Dimension(110, 32));
        for (Class c : this.classes) {
            classComboBox.addItem(c);
        }
        showClassButton = new JButton("Afficher classe");

        selectionPanel.add(classComboBox);
        selectionPanel.add(showClassButton);

        gbc.gridy = 1;
        gbc.insets = new Insets(10, 10, 16, 10);
        add(selectionPanel, gbc);

        // 3. Bouton créer une nouvelle classe
        createClassButton = new JButton("Créer une nouvelle classe");
        createClassButton.setPreferredSize(new Dimension(220, 36));
        gbc.gridy = 2;
        gbc.insets = new Insets(8, 10, 8, 10);
        add(createClassButton, gbc);

        // 4. Bouton quitter l'application
        quitButton = new JButton("Quitter l'application");
        quitButton.setPreferredSize(new Dimension(220, 36));
        gbc.gridy = 3;
        gbc.insets = new Insets(8, 10, 8, 10);
        add(quitButton, gbc);

        // Chargement initial et gestion de l'état du bouton "Afficher classe"
        //setClasses(initialClasses);

        // Actions des boutons
        showClassButton.addActionListener(e -> {
            Class selected = (Class) classComboBox.getSelectedItem();
            if (selected != null) {
                w.openClass(selected);
            }
            else {
                JOptionPane.showMessageDialog(
                        null,
                        "Aucune classe sélectionnée",
                        "Erreur",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        createClassButton.addActionListener(e -> {
            w.showCreateClassroom();
        });

        quitButton.addActionListener(e -> {
            w.exitPgm();
        });


    }

    public void refreshList(){
        this.classes = w.getClasses();
    };
}
