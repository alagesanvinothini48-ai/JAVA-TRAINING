import java.util.Scanner;
public class staticoddeven {
    static void check(int x){
        if(x%2==0){
           System.out.println("The number is even");
        }else{
            System.out.println("The number is odd");
        }

    }
    public static void main(String[] agrs){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to access");
        int x = sc.nextInt();
        check(x); 
    }
    
}
