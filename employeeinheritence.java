public class employeeinheritence {
    String name = "selva";
    int empID = 9987;
    int salary = 43500;

    void displayEmployeeInheritance() {
        System.out.println("Name: " + name);
        System.out.println("empID: " + empID);
        System.out.println("salary: " + salary);
    }

    public static void main(String[] args) {
        Developer d = new Developer();
        Manager m = new Manager();
        d.displayEmployeeInheritance();
        m.displayEmployeeInheritance();
    }
}

class Developer extends employeeinheritence {
}

class Manager extends employeeinheritence {
}


