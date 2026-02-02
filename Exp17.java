
class Employee {

    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    void displayInfo() {
        System.out.println("Employee Details:");
        System.out.println("Name: " + name);
        System.out.println("Salary: ₹" + salary);
    }
}

public class Exp17 {
    public static void main(String[] args) {
   
        Employee emp1 = new Employee("Rahul Sharma", 55000);
        Employee emp2 = new Employee("Neha Verma", 68000);

        emp1.displayInfo();
        System.out.println();
        emp2.displayInfo();
    }
}