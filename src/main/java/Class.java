import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;

public class Class {
    private String name;
    private int size;
    private ArrayList<Student> students;
    private ArrayList<Student> positions;

    public Class(int size){
        this.size = size;
        students = new ArrayList<>();
        positions = new ArrayList<>();
    }

    public Class(){
        name = "";
        size = 0;
        students = new ArrayList<>();
        positions = new ArrayList<>();
    }

    //setters
    public void setName(String name){this.name = name;}
    public void setSize(int size){this.size = size;}
    public void setStudents(ArrayList<Student> students){this.students = students;}
    public void setPositions(ArrayList<Student> positions){this.positions = positions;}

    // getters
    public String getName(){return name;}
    public int getSize(){return this.size;}
    public ArrayList<Student> getStudents(){
        return students;
    }
    public ArrayList<Student> getPositions(){
        return positions;
    }

    public Student findStudent(String name){
        for (Student s : students){
            if (s.getName().equals(name)){ return s;}
        }
        return null;
    }

    // modifiers
    public void addStudent(String student){
        students.add(new Student(student));
        if (students.size() > size){size = students.size();}
    }
    public void addStudent(Student student){
        students.add(student);
        if (students.size() > size){size = students.size();}
    }
    public void removeStudent(Student student){
        students.remove(student);
    }
    public void removeStudent(String student){
        students.removeIf(s -> s.getName().equals(student));
    }
    public void addPosition(String student, int index){
        positions.set(index, new Student(student));
    }
    public void addPosition(Student student, int index){
        positions.set(index, student);
    }

    //Tests constraints
    /*
    boolean isSameShelf (String student1, String student2){
        Student s1 = this.findStudent(student1);
        Student s2 = this.findStudent(student2);
        int s1i = positions.indexOf(s1);
        int s2i = positions.indexOf(s2);

        return (s1i%2 == 0)? s2i == s1i+1 : s1i == s2i+1;
    }
    boolean isCloseTo (String student1, String student2){
        Student s1 = this.findStudent(student1);
        Student s2 = this.findStudent(student2);
        int s1i = positions.indexOf(s1);
        int s2i = positions.indexOf(s2);

        if (s1i == s2i-1 || s1i == s2i+1){ return true;}
        if (s1i%2 == 0 && ( s2i == s1i+6 || s2i == s1i+7 || s2i == s1i-6 || s2i == s1i-7)) return true;
        return s2i == s1i + 5 || s2i == s1i + 6 || s2i == s1i - 5 || s2i == s1i - 6;
    }*/


    /* **Algorithme de placement**
     */
    public boolean placeStudents(){
        int count = 10000;
        int roomSize = 24;
        positions.clear();

        while (count > 0 && !PlaceOk()){
            positions.clear();
            for (int i=0; i<roomSize; i++){
                positions.add(null);
            }
            for (int i = 0; i<students.size(); i++){
                Student s = students.get(i);
                int placeIndex = -1;
                //Trouver une place
                while (placeIndex < 0 || positions.get(placeIndex) != null ){
                    placeIndex = (int)(Math.random()*positions.size());
                    //put frontRow
                    if (s.isFrontRow()) placeIndex = (int)(Math.random()*6);
                    //put nearFront
                    else if (s.isNearFront()) placeIndex = (int)(Math.random()*12);

                    //Tester binôme
                    if (s.getBinome() != null) {
                        Student neighbour = (placeIndex%2 ==0)? positions.get(placeIndex+1) : positions.get(placeIndex-1);
                        //Si assis à côté d'un autre élève, retourner -1;
                        if ( neighbour != null && neighbour.toString().equals(s.getBinome())) placeIndex = -1;
                    }
                }
            positions.add(placeIndex, s);
            }
            count--;
        }
        return PlaceOk();
    }

    public boolean PlaceOk(){
        if (positions.size() < size) return false;
        if (students.size() > size){ return false;}
        if (!positions.containsAll(students)) return false;
        if (positions.size()%2!=0) positions.add(null);

        for (int i = 0; i<positions.size();i++){
            Student s = positions.get(i);
            Student neighbor = (i%2 == 0)? positions.get(i+1) : positions.get(i-1);
            //frontRow
            if (s != null && s.isFrontRow() && i>5) return false;
            //front
            if (s != null && s.isNearFront() && i>11) return false;
            //sameShelf
            if (s != null &&s.getBinome() != null){
            }
        }

        return true;
    }



    //Constraints setters
    public void frontRow(String student){
        Student s = this.findStudent(student);
        if (s!=null){
            s.setFrontRow(true);
        }
    }
    public void nearFront(String student){
        Student s = this.findStudent(student);
        if (s!=null){
            s.setNearFront(true);
        }
    }
    public void sameShelf(String student1, String student2){
        Student s1 = this.findStudent(student1);
        Student s2 = this.findStudent(student2);

        if (s1!=null && s2!=null){
            s1.setBinome(s2);
            s2.setBinome(s1);
        }
    }
    public void notSameShelf(String student1, String student2){
        Student s1 = this.findStudent(student1);
        Student s2 = this.findStudent(student2);

        if (s1!=null && s2!=null){
            s1.addNotSameShelf(s2);
            s2.addNotSameShelf(s1);
        }
    }
    public void notNear(String student1, String student2){
        Student s1 = this.findStudent(student1);
        Student s2 = this.findStudent(student2);

        if (s1!=null && s2!=null){
            s1.addNotNear(s2);
            s2.addNotNear(s1);
        }
    }

    @Override
    public String toString(){return name;}
}
