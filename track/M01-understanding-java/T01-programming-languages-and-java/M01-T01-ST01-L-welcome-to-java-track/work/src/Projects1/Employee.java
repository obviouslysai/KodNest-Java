package Projects1;

public class Employee {
    int empID;
    String name;
    int salary;

    Employee() {
        this.empID = 0;
        this.name = "Null";
        this.salary = 0;
    }

    Employee(int empID, String name) {
        this.empID = empID;
        this.name = name;
        this.salary = 0;
    }

    Employee(int empID, String name, int salary) {
        this.empID = empID;
        this.name = name;
        this.salary = salary;
    }

    int annualSalary() {
        return salary * 12;
    }

    void display() {
        System.out.println("Employee ID: " + empID);
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Salary: " + salary);
        System.out.println("Anuual Salary : " + annualSalary());
    }
}
