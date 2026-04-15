import java.util.*;

class Main {
    static ArrayList<Student> list = new ArrayList<>();

    public static void main(String[] args) {

        addStudent(1, "Ravi", 20);
        addStudent(2, "Anu", 19);

        displayStudents();
    }

    static void addStudent(int id, String name, int age) {
        list.add(new Student(id, name, age));
    }

    static void displayStudents() {
        for (Student s : list) {
            System.out.println(s.id + " " + s.name + " " + s.age);
        }
    }
}