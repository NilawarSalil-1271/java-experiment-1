// Parent 1 (Interface)
interface FY {
    String gradeFY = "A (First Year)";
}

// Parent 2 (Interface)
interface SY {
    String gradeSY = "B+ (Second Year)";
}

// Child combines both using 'implements'
class Student implements FY, SY {
    String name = "Salil";

    void displayDetails() {
        System.out.println("Student: " + name);
        System.out.println("FY Grade: " + gradeFY); // From FY interface
        System.out.println("SY Grade: " + gradeSY); // From SY interface
    }
}

public class MultipleInheritance {
    public static void main(String[] args) {
        Student student1 = new Student();
        student1.displayDetails();
    }
}