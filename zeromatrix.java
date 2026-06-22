import java.util.*;
public class zeromatrix {
    public static void set_matrix_zeroes(int[][]matrix){
int  rows=matrix.length;
int columns=matrix[0].length;
boolean firstcolzero=false;
for(int i=0;i<rows;i++)
{
    if(matrix[i][0]==0)firstcolzero=true;
    for(int j=1;j<columns;j++){
        if(matrix[i][j]==0){
            matrix[i][0]=0;
            matrix[0][j]=0;
        }
    }
   }  
   for(int i=rows-1;i>=0;i--){
    for(int j=columns-1;j>=1;j--){
        if(matrix[i][0]==0||matrix[0][j]==0){
        matrix[i][j]=0;
        }
    }
    if(firstcolzero)matrix[i][0]=0;
   } 
for(int i=0;i<rows;i++){
    for(int j=0;j<columns;j++){
        System.out.print(matrix[i][j]+" ");
    }
    System.out.println();
}
   
 }
 public static void main(String[] args) {
     Scanner sc=new Scanner (System.in);
    int[][] matrix = {
    {1, 2, 3},
    {0, 5, 6},
    {7, 8, 0}
};
set_matrix_zeroes(matrix);
     
 }
}
