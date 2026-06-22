    import java.util.Scanner;
    public class Array5 {
        public static void Sum_average(int arr[],int n){
            int sum=0;
            for(int i=0;i<n;i++){
                sum=sum+arr[i];
            }
            int average =sum/n;
            System.out.println(sum);
            System.out.println(average);

        }

        public static void main(String[] args) {
            Scanner sc= new Scanner(System.in);
            int n=sc.nextInt();
            int arr[]=new int[n];
            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }
            Sum_average(arr, n);
        }
    }
