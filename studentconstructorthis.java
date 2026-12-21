public class studentsconstructor3 {
    String name;
    int age;
    String department;

    public studentsconstructor3() {
        name = "Unknown";
        age = 0;
        department = "Not assign";
    }

    public studentsconstructor3(String n) {
        name = n;
        age = 20;
        department = "CS";
    }

    public studentsconstructor3(String n, int a) {
        name = n;
        age = a;
        department = "EEE";
    }

    public studentsconstructor3(String n, int a, String department) {
        name = n;
        age = a;
        this.department = department;
    }

    void displaystudent() {
        System.out.println("Student name:" + name);
        System.out.println("Student age:" + age);
        System.out.println("Student department:" + department);
    }

    public static void main(String[] args) {
        studentsconstructor3 s1 = new studentsconstructor3();
        studentsconstructor3 s2 = new studentsconstructor3("ABC");
        studentsconstructor3 s3 = new studentsconstructor3("XYZ", 20);
        studentsconstructor3 s4 = new studentsconstructor3("DFG", 26, "AIDS");

        s1.displaystudent();
        s2.displaystudent();
        s3.displaystudent();
        s4.displaystudent();
    }
}
