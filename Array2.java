 import java.util.Scanner;
public class Array2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int  marks[]= new int [n];
        for(int i=0;i<n;i++){
            marks[i]=sc.nextInt();
        
        }

        for(int i=n-1;i>=0;i--){
            System.out.print(marks[i]+" ");
        }
    }
}
