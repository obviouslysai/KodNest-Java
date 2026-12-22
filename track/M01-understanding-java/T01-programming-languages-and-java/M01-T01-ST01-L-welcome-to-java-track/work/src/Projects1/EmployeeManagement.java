package Projects1;

public class EmployeeManagement {
    public static void main(String[] args) {
        Employee emp1 = new Employee();
        Employee emp2 = new Employee(576483, "Raja");
        Employee emp3 = new Employee(547392, "Sai Krishna", 50000);
        emp1.display();
        emp2.display();
        emp3.display();

    }
}
