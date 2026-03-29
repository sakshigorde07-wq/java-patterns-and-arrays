package OOPS;

class Student {
    String name;
    int marks;

    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
}

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student();
        Student s2 = new Student();
        
        s1.name = "Sakshi";
        s1.marks = 143;
        
        s2.name = "Krunal";
        s2.marks = 146;

        s1.displayInfo();
        s2.displayInfo();
    }
}