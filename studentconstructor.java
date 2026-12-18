public class studentconstructor {
    String name;
    int age;

    studentconstructor(String n,int a){
        name = n;
        age = a;

    }

    void display(){
        System.out.println("student name:" + name);
        System.out.println("student Age:" + age);
    }
    

    public static void main(String[] args){
        studentconstructor s1 = new studentconstructor("ABC",21);
        studentconstructor s2 = new studentconstructor("XYZ",20);
        s1.display();
        s2.display();

    }
}    
