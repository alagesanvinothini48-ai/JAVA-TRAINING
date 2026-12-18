public class students {
    String name;

     static void changeName(students s){
     s.name ="xyz";
    }
public static void main(String[] agrs){
    students s1 = new students();
    s1.name = "ABC";
    System.out.println("before:" + s1.name);
    changeName(s1);
    System.out.println("After:" + s1.name);
}
}
  