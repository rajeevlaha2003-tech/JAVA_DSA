import java.util.Scanner;
public class Array4 {
    public static int maximum_element(int arr[],int n){
        int max_sum=arr[0];
        for(int i=1;i<n;i++){
            if(arr[i]>max_sum){
            max_sum=arr[i];
        }
           
        }
          return max_sum;
       
    }
    public static void main (String[] args){
        Scanner sc=new Scanner (System.in);
        int n=sc.nextInt();
        int arr[]=new int [n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int result=maximum_element(arr,n);
        System.out.println(result);


    }
}
