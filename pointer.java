import java.util.Scanner;
import java.util.Arrays;
public class pointer {
    public static int target_sum(int[] arr,int n,int k){
        int left=0;
        int right=arr.length-1;
        while(left<right){
            int sum =arr[left]+arr[right];  
            if(sum==k){
                System.out.println("pair"+ arr[left]+ ","+ arr[right]);
                break;
            }
            if(sum<k){
                left++;
            }
        else{
            right--;
        }
    }
}
}
