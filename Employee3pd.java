class Employee3pd{
    private int salary = 300000;
    int age = 20;
    protected String department = "IT";
    public String name = "XYZ";

    public void displayDetails(){
        System.out.println (salary);
        System.out.println (age);
        System.out.println (department);
        System.out.println (name);


    }
    public static void main(String[] args){
        Employee3pd e = new Employee3pd();
        e.displayDetails();
        System.out.println("Name:" + e.name);
        System.out.println("Age:" + e.age);
        System.out.println("Department:" + e.department);
         System.out.println("Salary:" + e.salary);
    }



    
}
