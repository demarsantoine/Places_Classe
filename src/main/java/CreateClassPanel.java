import javax.swing.*;

public class CreateClassPanel extends JPanel {
    private Window w;
    private int classSize;
    private Class c;
    String  className;


    public CreateClassPanel(Window w){
        super();
        int classSize = 0;
        this.w = w;
        this.c =  new Class();
        this.className = "";
    }


    public void resetForm(){
        this.classSize = 0;
        this.c = new Class();
        this.className = "";
    }
}
