import java.util.Scanner;
public class transposearray {
    public static void main(String [] agrs){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter rows:");
        int rows = sc.nextInt();
        System.out.print("Enter columns:");
        int columns = sc.nextInt();
        int[][]matrix = new int[rows][columns];
        System.out.println("Enter the matrix:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                matrix[j][i] = sc.nextInt();
            }
        }


        int[][]  transpose = new int[columns][rows];
        for(int  i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                transpose[j][i] = matrix[i][j];
            }
        }
        System.out.println("Tranpose Matrix:");
        for(int i=0;i<columns;i++){
            for(int j=0;j<rows;j++){
                System.out.print(transpose[i][j] + " " );

            }
            System.out.println();
        }
        sc.close();
    
    }
}
