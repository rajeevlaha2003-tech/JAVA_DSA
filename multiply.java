import java.util.Scanner;
public class multiply {
    public static int MultiplyNo(int a,int b){
        int sum=a*b;
     return a*b;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
          int b=sc.nextInt();
      int sum=MultiplyNo(a,b);     
      System.out.println(sum) ;
    }
    
}
