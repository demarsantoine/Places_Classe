import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ClassPanel extends JPanel {
    int ROWS = 4;
    int BENCHES_PER_ROW = 3;
    int SEATS_PER_BENCH= 2;

    private Window w;
    private Class classGroup;
    private ClassRoom classRoom;

    private final JPanel studentsListPanel;
    private final JPanel seatingGridPanel;
    private final JButton addStudentButton;
    private final JButton generateSeatsButton;
    private final JButton addConstraintButton;

    public ClassPanel(Window w){
        super();
        this.w = w;

        setLayout(new BorderLayout(12, 0));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        // --- Panneau latéral gauche : liste des élèves + boutons ---
        JPanel leftPanel = new JPanel(new BorderLayout(0, 10));
        leftPanel.setPreferredSize(new Dimension(200, 0));
        leftPanel.setBorder(BorderFactory.createTitledBorder("Élèves"));

        JPanel topButtonsPanel = new JPanel(new GridLayout(3, 1, 0, 6));
        addStudentButton = new JButton("Ajouter un élève");
        addStudentButton.addActionListener(e -> {
            String studentName = JOptionPane.showInputDialog(
                    null,
                    "Entrer le nom de l'élève : ",
                    "",
                    JOptionPane.QUESTION_MESSAGE
            );
            if (studentName != null) {
                classGroup.addStudent(studentName);
            }
            this.refresh();
        });

        generateSeatsButton = new JButton("Générer des places");
        generateSeatsButton.addActionListener(e -> {
            classGroup.placeStudents();
            this.refresh();
        });

        addConstraintButton = new JButton("Ajouter une contrainte");
        addConstraintButton.addActionListener(e -> {});


        topButtonsPanel.add(addStudentButton);
        topButtonsPanel.add(generateSeatsButton);
        topButtonsPanel.add(addConstraintButton);
        studentsListPanel = new JPanel();
        studentsListPanel.setLayout(new BoxLayout(studentsListPanel, BoxLayout.Y_AXIS));

        JScrollPane scrollPane = new JScrollPane(studentsListPanel);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        leftPanel.add(topButtonsPanel, BorderLayout.NORTH);
        leftPanel.add(scrollPane, BorderLayout.CENTER);


        // --- Panneau droit : disposition de la classe ---
        JPanel rightPanel = new JPanel(new BorderLayout(0, 12));
        rightPanel.setBorder(BorderFactory.createTitledBorder("Plan de classe (vue professeur)"));

        JLabel teacherDeskLabel = new JLabel("BUREAU DU PROFESSEUR (AVANT)", SwingConstants.CENTER);
        teacherDeskLabel.setOpaque(true);
        teacherDeskLabel.setBackground(new Color(225, 232, 240));
        teacherDeskLabel.setFont(teacherDeskLabel.getFont().deriveFont(Font.BOLD, 13f));
        teacherDeskLabel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));

        seatingGridPanel = new JPanel(new GridLayout(ROWS, 1, 0, 12));
        seatingGridPanel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        rightPanel.add(teacherDeskLabel, BorderLayout.NORTH);
        rightPanel.add(seatingGridPanel, BorderLayout.CENTER);

        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);

        //refresh();
    }

    public void refresh() {
        refreshStudentsList();
        refreshSeatingGrid();
        revalidate();
        repaint();
    }

    private void refreshStudentsList() {
        studentsListPanel.removeAll();

        ArrayList<Student> eleves = classGroup.getStudents();
        if (eleves != null) {
            for (Student student : eleves) {
                studentsListPanel.add(createStudentRow(student.toString()));
            }
        }
    }

    private JPanel createStudentRow(String student) {
        JPanel row = new JPanel(new BorderLayout(8, 0));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        row.setPreferredSize(new Dimension(220, 36));
        row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(230, 230, 230)),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));
        row.setBackground(Color.WHITE);
        row.setOpaque(true);

        JLabel nameLabel = new JLabel(student);

        JButton removeButton = new JButton("✕");
        removeButton.setMargin(new Insets(1, 6, 1, 32));
        removeButton.setFocusable(false);
        removeButton.setToolTipText("Retirer " + student);
        removeButton.setVisible(false);

        removeButton.addActionListener(e -> {
            classGroup.removeStudent(student);
            refresh();
        });

        // Détection du survol sur la ligne, le label ou le bouton
        MouseAdapter hoverAdapter = new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                row.setBackground(new Color(245, 248, 255));
                removeButton.setVisible(true);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                Point p = SwingUtilities.convertPoint(
                        e.getComponent(), e.getPoint(), row
                );
                if (!row.contains(p)) {
                    row.setBackground(Color.WHITE);
                    removeButton.setVisible(false);
                }
            }
        };

        row.addMouseListener(hoverAdapter);
        nameLabel.addMouseListener(hoverAdapter);
        removeButton.addMouseListener(hoverAdapter);

        row.add(nameLabel, BorderLayout.CENTER);
        row.add(removeButton, BorderLayout.EAST);

        return row;
    }

    /**
     * Construit les 4 rangées de 3 bancs de 2 places selon le tableau positions.
     */
    private void refreshSeatingGrid() {
        seatingGridPanel.removeAll();
        ArrayList<Student> positions = classGroup.getPositions();

        for (int rowIdx = 0; rowIdx < ROWS; rowIdx++) {
            JPanel rowPanel = new JPanel(new GridLayout(1, BENCHES_PER_ROW, 16, 0));

            for (int benchIdx = 0; benchIdx < BENCHES_PER_ROW; benchIdx++) {
                JPanel benchPanel = new JPanel(new GridLayout(1, SEATS_PER_BENCH, 6, 0));
                benchPanel.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(140, 150, 165), 1, true),
                        BorderFactory.createEmptyBorder(6, 6, 6, 6)
                ));
                benchPanel.setBackground(new Color(248, 250, 252));

                for (int seatIdx = 0; seatIdx < SEATS_PER_BENCH; seatIdx++) {
                    int posIndex = (rowIdx * BENCHES_PER_ROW * SEATS_PER_BENCH)
                            + (benchIdx * SEATS_PER_BENCH)
                            + seatIdx;

                    String occupant = (positions != null && posIndex < positions.size() && positions.get(posIndex)!=null) ?
                            positions.get(posIndex).toString()
                            : null;

                    benchPanel.add(createSeatLabel(posIndex, occupant));
                }

                rowPanel.add(benchPanel);
            }

            seatingGridPanel.add(rowPanel);
        }
    }

    private JLabel createSeatLabel(int posIndex, String occupant) {
        String text = (occupant != null)
                ? "<html><center><b>" + occupant + "</b><br><font size='-2' color='gray'>#" + posIndex + "</font></center></html>"
                : "<html><center><font color='gray'>Libre<br>#" + posIndex + "</font></center></html>";

        JLabel seatLabel = new JLabel(text, SwingConstants.CENTER);
        seatLabel.setOpaque(true);
        seatLabel.setBackground(occupant != null ? new Color(219, 234, 254) : Color.WHITE);
        seatLabel.setBorder(BorderFactory.createLineBorder(new Color(203, 213, 225)));
        return seatLabel;
    }

    public void loadClass(Class c){
        this.classGroup = c;
    };
}
