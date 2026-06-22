import java.util.Scanner;
public class two_d_array2 {
    public static void main(String[] args ){
        Scanner sc= new Scanner(System.in);
        int rows=sc.nextInt();
        int columns=sc.nextInt();
         int matrix[][]=new int [rows][columns];
         for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                matrix[i][j]=sc.nextInt();
            }
         }
         int row_wise_sum=0;
 for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
            row_wise_sum = row_wise_sum+matrix[i][j];
            }
            return  row_wise_sum;
        }
         

    }
    
}
