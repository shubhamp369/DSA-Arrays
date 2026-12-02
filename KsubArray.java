public class KsubArray {
    public static int maxSubArray(int arr[]){
        int k=15;
        int right=0;
        int left=0;
        int maxLength=0;
        int sum=arr[0];
        while(right<arr.length){
            while(left<=right&&sum>k){
                sum=sum-arr[left];
                left++;
            }
            if(sum==k){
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
        int arr[]={10, 5, 2, 7, 1, 9 };
        System.out.println(maxSubArray(arr));

    }
}
