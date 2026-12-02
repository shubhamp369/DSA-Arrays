import java.util.HashMap;

//this is optimal approach can be implemented for all positive and negative element in array
public class MaxSubArrayZeroSum {
    public static int subArray(int arr[]){
        int sum=0;
        int maxlength=0;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
            if(sum==0){
                maxlength=i+1;
            }
            else{
                if(map.containsKey(sum)){
                    maxlength=Math.max(maxlength,i-map.get(sum));

                }
                else{
                    map.put(sum,i);
                }
            }

        }
        return maxlength;
    }

    public static void main(String[] args) {
        int arr[]={9, -3, 3, -1, 6, -5}; //o/p=5
        System.out.println("max subarray for zero sum "+ MaxSubArrayZeroSum.subArray(arr));
    }

}
