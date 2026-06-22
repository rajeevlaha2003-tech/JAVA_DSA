public class leetcode238 {
    public static int []self_product(int nums[]){
        int n=nums.length;
        int answer[]=new int[n];
        for(int i=0;i<n;i++){
            int product=1;
            for(int j=0;j<n;j++){
                if(i!=j){
                    product=product*nums[j];

                }

            }
            answer[i]=product;
        }
        return answer;
    }
    public  static void main(String[] args){
        int nums[]={2,4,5,7,9};
         int result[] = self_product(nums);

       for (int val : result) {
            System.out.print(val + " ");
    }
}
}
