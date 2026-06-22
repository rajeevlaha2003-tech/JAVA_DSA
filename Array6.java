import java.util.Scanner;
public class Array6 {
    public static void Even_Odd(int arr[],int n){
        int even_count=0;
        int odd_count=0;
        for(int i=0;i<n;i++){
         if(arr[i]%2==0){
            even_count++;
         }
         else{
            odd_count++;
         }
        }

        System.out.println(even_count);
        System.out.println(odd_count);
    }
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int arr[]= new int[n];
    for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
    }
    Even_Odd(arr,n);
    }
}
