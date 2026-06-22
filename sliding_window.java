import java.util.Scanner;
 
public class sliding_window {
    public static int MaxSum(int [] arr,int k,int n){
        int windowsum=0;
        int MaxSum=0;
        for(int i=0;i<k;i++){
                windowsum+=arr[i];
            }
        MaxSum=windowsum;
        for(int i=k;i<n;i++){
            windowsum+=arr[i]-arr[i-k];
            MaxSum=Math.max(MaxSum,windowsum);
          

        }
          return MaxSum;


    }
    public static void main(String[] args){
       
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr = new int[n];
 for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int k=sc.nextInt();

        System.out.println(MaxSum(arr,k,n));
    }
    
}
