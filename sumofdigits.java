import java.util.Scanner;
class sumofdigits {
    static int sumofdigits(int n){
        if(n==0){
            return 0;
        }else{
            return (n%10) + sumofdigits(n/10);
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sc.nextInt();
        System.out.println("Sum of "+num+ sumofdigits(num));
    }
    
}
