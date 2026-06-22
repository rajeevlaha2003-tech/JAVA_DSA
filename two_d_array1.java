import java.util.Scanner;
public class two_d_array1 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int rows =sc.nextInt();
        int columns=sc.nextInt();
        int [][] matrix=new int [rows][columns];
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                matrix[i][j]=sc.nextInt();
            }
        }
        int maximum=0;
        int minimum=matrix[0][0];
         for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                if(matrix[i][j]>maximum){
                    maximum=matrix[i][j];
                }
                if(matrix[i][j]< minimum){
                    minimum=matrix[i][j];
                }
            }
            }
            System.out.println("maximum = "+ maximum+","+"minimum ="+ minimum);
    }
}
