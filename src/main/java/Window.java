import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;

public class Window extends JFrame {
    private static CardLayout cardLayout;
    private static JPanel mainContainer;
    private ArrayList<Class> classes;
    private final JsonClassManager jsonClassManager =  new JsonClassManager();

    private MenuPanel menuPanel;
    private ClassPanel classPanel;
    private CreateClassPanel createClassPanel;

    public Window(){
        super("Générateur de places");
         try {
             this.classes = jsonClassManager.loadClasses();
        }catch (Exception e){ e.printStackTrace();}
        this.menuPanel = new MenuPanel(this);
        this.classPanel = new ClassPanel(this);
        this.createClassPanel = new CreateClassPanel(this);

        cardLayout = new CardLayout();
        mainContainer = new JPanel(cardLayout);
        mainContainer.add(menuPanel, "MENU");
        mainContainer.add(classPanel, "CLASS");
        mainContainer.add(createClassPanel, "CREATE_CLASS");

        //this.setResizable(false);
        this.setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);

        addWindowListener(new WindowAdapter(){
            @Override
            public void windowClosing(WindowEvent e){
                exitPgm();
            }
        });

        this.add(mainContainer);
    }
    public Window(ArrayList<Class> classes){
        super("Générateur de places");

        this.classes = classes;
        this.menuPanel = new MenuPanel(this);
        this.classPanel = new ClassPanel(this);
        this.createClassPanel = new CreateClassPanel(this);

        cardLayout = new CardLayout();
        mainContainer = new JPanel(cardLayout);
        mainContainer.add(menuPanel, "MENU");
        mainContainer.add(classPanel, "CLASS");
        mainContainer.add(createClassPanel, "CREATE_CLASS");

        //this.setResizable(false);
        this.setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);

        addWindowListener(new WindowAdapter(){
            @Override
            public void windowClosing(WindowEvent e){
                exitPgm();
            }
        });

        this.add(mainContainer);
    }

    public void addClass(Class c){
        classes.add(c);
    }
    public void removeClass(Class c){
        classes.remove(c);
    }
    public ArrayList<Class> getClasses(){
        return classes;
    }

    public void showMenu() {
        menuPanel.refreshList(); // met à jour la liste si une classe a été créée/modifiée
        this.showView("MENU");
        cardLayout.show(mainContainer, "MENU");
    }

    public void openClass(Class c) {
        classPanel.loadClass(c);
        classPanel.refresh();
        this.showView("CLASS");
        //cardLayout.show(mainContainer, "CLASS");
    }

    public void showCreateClassroom() {
        createClassPanel.resetForm();
        this.showView("CREATE_CLASS");
        //cardLayout.show(mainContainer, "CREATE_CLASS");
    }

    public void showView(String viewName) {
        //Afficher le niveau
        cardLayout.show(mainContainer, viewName);

        //Trouver le composant qui est afficher
        for (Component comp : mainContainer.getComponents()) {
            if (comp.isVisible()){
                mainContainer.setPreferredSize(comp.getPreferredSize());
                this.pack();
                this.setLocationRelativeTo(null);
                //Lui donner le focus pour les touches (plus nécessaire)
                javax.swing.SwingUtilities.invokeLater(comp::requestFocusInWindow);
                break;
            }
        }
    }

    public void exitPgm () {
        String[] options = {"Oui","Non"};
        int save = JOptionPane.showOptionDialog(
                null,
                "Voulez-vous sauvegarder ?",
                "Save",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );
        if (save == 0){
            try {
                jsonClassManager.saveClasses(classes);
            }catch (Exception e){
                e.printStackTrace();
            }
        }
        this.dispose();
        System.exit(0);
    }



}
