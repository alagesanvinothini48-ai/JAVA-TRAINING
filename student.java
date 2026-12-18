
public class student {
    String name;
    String rollnumber;
    String mark;

    void displaystudent() {
        System.out.println("student rollnumber: " + rollnumber);
        System.out.println("student mark: " + mark);
        System.out.println("student name: " + name);
    }
    

    public static void main(String[] args) {

        
        student s1 = new student();
        s1.rollnumber = "23456";
        s1.mark = "79";
        s1.name = "vino";
        s1.displaystudent();
    }
}
