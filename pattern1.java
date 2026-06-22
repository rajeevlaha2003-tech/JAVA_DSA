import java.util.Scanner;
public class pattern1 {
    public static void Patter1(int n){
        for(int i=0;i<n;i++){
         for (int j=1;j<=i;j++){
            System.out.print("*");
         }
         System.out.println(" ");
        }
       return; 
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
Patter1(n);


                
    }
    
}
