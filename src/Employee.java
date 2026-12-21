
import java.util.Scanner;

/**
 * Represents a staff user who accesses inventory operations (inheritance and polymorphism).
 */
public class Employee extends User {

    private double salary;

    Employee() {
        this("unknown", 0);
    }

    Employee(String name, double salary) {
        super(name);
        this.salary = salary;
    }

    public void calcBonus() {
        System.out.printf("Employee %s (ID: %d) got a bonus of %.2f SAR\n", super.getName(), super.getId(),
                this.salary * 0.1);
    }

    public void totalNum() {
        System.out.printf("Total number of Employees: %d\n", getTotalUsers());
    }

    @Override
    public String getRole() {
        return "Employee";
    }

    @Override
    public String toString() {
        return String.format("%s | Salary: %.2f SAR", super.toString(), salary);
    }

    @Override
    public void runSession(Scanner input, Inventory inventory) {
        StaffMenu.run(this, input, inventory);
    }
}
