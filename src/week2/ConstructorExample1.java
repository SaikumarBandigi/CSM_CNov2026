package week2;

class Student {
    String name;
    int id;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
    Student(String name) {
        System.out.println(name);
    }
}
public class ConstructorExample1 {
    public static void main(String[] args) {
        Student obj = new Student("sai");
        Student obj1 = new Student(1, "amy");
    }
}
