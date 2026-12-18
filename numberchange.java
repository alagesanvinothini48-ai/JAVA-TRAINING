public class numberchange {
    static void change(int x){
        x = 20;
        System.out.println("Inside Method:" + x);
    }
    public static void main(String[] agrs){
        int a = 10;
        System.out.println("Before method:" + a);
        change(a);
        System.out.println("After method:" + a);
    }
    
}
