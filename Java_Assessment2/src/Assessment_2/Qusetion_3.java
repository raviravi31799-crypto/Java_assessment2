package Assessment_2;
class Employee {

    int employeeId;
    String name;
    String designation;
    double salary;

    Employee(int employeeId, String name, String designation, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.designation = designation;
        this.salary = salary;
    }
    void displayInfo() {
        System.out.println("Employee Name: " + name);
        System.out.println("Designation: " + designation);
        System.out.println("Salary: " + salary);
    }
    void increaseSalary(double percentage) {
        salary = salary + (salary * percentage / 100);
    }

    void increaseSalary(double percentage, double bonus) {
        salary = salary + (salary * percentage / 100) + bonus;
    }
}

public class Qusetion_3 {
    public static void main(String[] args) {

        Employee emp = new Employee(111, "John", "Developer", 50000);

        System.out.println("Employee Details:");
        emp.displayInfo();

        
        emp.increaseSalary(10);
        System.out.println("After 10% Salary Increase:");
        emp.displayInfo();

        
        emp.increaseSalary(5, 2000);
        System.out.println("After 5% Increase with Bonus:");
        emp.displayInfo();
    }
}



