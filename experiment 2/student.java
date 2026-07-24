public class student {
    
}
class Student {

String name,department;
    int rollNo,marks;
   
    Student() {
        name = "Salil";
        rollNo = 101;
        department = "CSE";
        marks = 90;
    }

    Student(String n, int r, String d, int m) {
        name = n;
        rollNo = r;
        department = d;
        marks = m;
    }

    void display() {
        System.out.println("Name       : " + name);
        System.out.println("Roll No    : " + rollNo);
        System.out.println("Department : " + department);
        System.out.println("Marks      : " + marks);
        System.out.println();
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Rahul", 102, "IT", 85);

        s1.display();
        s2.display();
    }
}