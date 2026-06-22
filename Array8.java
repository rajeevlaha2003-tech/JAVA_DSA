import java.util.Scanner;
public class Array8 {
    public static void Second_largest(int arr[],int n){
        int largest=Integer.MIN_VALUE;
        int Second_largest=Integer.MIN_VALUE;
        if (n<2){
            System.out.println("Array should have atleast 2 Elements");
            return;
        }
        for(int  num: arr){
            if(num>largest){
                Second_largest=largest;
                largest=num;

            }
            else if(num>Second_largest && num!= largest){
                Second_largest=num;
            }

        }
        if(Second_largest==Integer.MIN_VALUE){
            System.out.println("No second largest elemnt exists");
        }
        else{
            System.out.println("Second largest element is "+ Second_largest);
        }
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int [n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();

        }
        Second_largest(arr, n);
    }
    
}
