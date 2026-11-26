import java.util.ArrayList;

public class Student {
    private String name;
    boolean frontRow;
    boolean nearFront;
    String binome;
    ArrayList<String> notSameShelf;
    ArrayList<String> notNear;

    public Student() {
        this.name = "";
        this.frontRow = false;
        this.nearFront = false;
        this.binome = null;
        this.notSameShelf = new ArrayList<>();
        this.notNear = new ArrayList<>();
    }

    public Student(String name) {
        this.name = name;
        this.frontRow = false;
        this.nearFront = false;
        this.binome = null;
        this.notSameShelf = new ArrayList<>();
        this.notNear = new ArrayList<>();
    }

    //Getters
    public String getName() {
        return name;
    }
    public boolean isFrontRow() {
        return frontRow;
    }
    public boolean isNearFront() {
        return nearFront;
    }
    public String getBinome() {
        return binome;
    }
    public ArrayList<String> getNotSameShelf() {
        return notSameShelf;
    }
    public ArrayList<String> getNotNear() {
        return notNear;
    }

    //Setters
    public void setName(String name) {this.name = name;}
    public void setFrontRow(boolean frontRow) {
        this.frontRow = frontRow;
    }
    public void setNearFront(boolean nearFront) {
        this.nearFront = nearFront;
    }
    public void setBinome(Student binome) {
        this.binome = binome.toString();
    }
    public void setNotSameShelf(ArrayList<String> notSameShelf) {
        this.notSameShelf = notSameShelf;
    }
    public void setNotNear(ArrayList<String> notNear) {
        this.notNear = notNear;
    }

    //Modifiers
    public void addNotSameShelf(Student s){notSameShelf.add(s.toString());}
    public void addNotNear(Student s){notNear.add(s.toString());}

    @Override
    public String toString() {return this.name;}

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student s = (Student)o;
        return this.name.equals(s.name);
    }
}
