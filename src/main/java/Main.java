import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Class> classes = new ArrayList<>();

        Class G2 = generate2G();
        classes.add(G2);


        Window w = new Window(classes);
        w.setSize(1600,800);
        w.setVisible(true);
        w.showMenu();
        //w.showView("MENU");

    }
    private static Class generate2G (){
        Class c = new Class();
        c.setName("2cG");
        c.addStudent("Wissam");
        c.addStudent("Olivier");
        c.addStudent("Laude");
        c.addStudent("Leyre");
        c.addStudent("Miala");

        c.frontRow("Wissam");
        c.notSameShelf("Miala","Olivier");
        c.sameShelf("Laude","Leyre");
        return c;
    }
}
