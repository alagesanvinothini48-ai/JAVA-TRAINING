public class methodoverloading {
    static int add(int a,int b){
        return a+b;
    }
    static int sub(int a,int b, int c){
        return a-b-c;
    }
    static double sub(double a,double b){
        return a-b;
    }

    public static void main(String [] agrs){
        System.out.println(add (30 ,40));
        System.out.println(sub (90,50,70));
        System.out.println(sub (30.7,40.78));


    }
     
    
}
