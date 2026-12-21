public class getset {
    private String name;
    private int marks;
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
    public void setMarks(int marks){
        if(marks>0&& marks<=100){
            this.marks=marks;
        }else{
            System.out.println("Invalid Marks");
        }
    }
    public int getMarks(){
        return marks;
    }
    public static void main(String[] args){
        getset s1=new getset();
        s1.setName("vino");
        s1.setMarks(90);
        System.out.println("name:" + s1.getName());
        System.out.println("marks:" + s1.getMarks());



    } 

    
}
