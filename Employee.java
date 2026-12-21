public class Employee {
    int empId;
    String empName;
    double salary;

    Employee(int id, String name, double sal) {
        empId = id;
        empName = name;
        salary = sal;
    }

    // Method to display employee details
    void display() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Employee Salary: " + salary);
    }

    public static void main(String[] args) {

        // Creating objects using constructor
        Employee emp1 = new Employee(101, "Rahul", 25000);
        Employee emp2 = new Employee(102, "Priya", 30000);

        // Display employee details
        emp1.display();
        System.out.println();
        emp2.display();
    }
}
