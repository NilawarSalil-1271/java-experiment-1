class Employee {
    String name = "Alex";
    double salary = 50000;
}

class Manager extends Employee {
    double bonus = 10000;

    void display() {
        System.out.println("Manager: " + name + " | Salary: $" + salary + " | Bonus: $" + bonus);
    }
}

class Clerk extends Employee {
    double allowance = 3000;

    void display() {
        System.out.println("Clerk: " + name + " | Salary: $" + salary + " | Allowance: $" + allowance);
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {
        Manager m = new Manager();
        Clerk c = new Clerk();
        
        m.display();
        c.display();
    }
}