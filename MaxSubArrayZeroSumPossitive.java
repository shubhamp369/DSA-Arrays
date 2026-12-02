public class MaxSubArrayZeroSumPossitive {
    public static int maxSubArrayBruteForce(int arr[]){
        int targetSum = 15;
        int maxLength=0;
        int j;
        for(int i=0;i<arr.length;i++){

            for( j=i;j<arr.length;j++){
                int sum=0;
            for(int k=i;k<=j;k++){
                sum=sum+arr[k];
            }
                if(sum==targetSum){
                    maxLength=Math.max(maxLength,j-i+1)  ;
                }
            }

        }
        return maxLength;
    }
    public static int maxSubArrayOptimal(int arr[]){
        //sliding window
        int left=0;
        int right=0;
        int sum=arr[0];
        int maxLength=0;
        int targetSum=15;
        while(right<arr.length){
            while(left<=right&&sum>targetSum){
                sum=sum-arr[left];
                left++;
            }
            if(sum==targetSum){
                maxLength=Math.max(maxLength,right-left+1);
            }
            right++;
            if(right<arr.length){
                sum=sum+arr[right];
            }

        }
    return maxLength;
    }
    public static void main(String[] args) {
    int arr[]={10, 5, 2, 7, 1, 9}; //o/p=4
        System.out.println(maxSubArrayBruteForce(arr));
        System.out.println(maxSubArrayOptimal(arr));
    }
}
