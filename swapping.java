public class swapping{

    public static int[] swapElements(int arr[],int target){
        int n=arr.length;
        int start=0;
        int end=arr.length-1;
        while(start<end){
            if(arr[end]==target){
                int temp=arr[start];
                arr[start]=arr[end];
                arr[end]=temp;
                break;
            }
            end--;
        }
        return arr;
    }
    public static int[]swapUsingLoop(int arr[],int target,int value){
        int targetIndex=-1;
        int valueIndex=-1;
        //find target
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                targetIndex=i;
            }
            if(arr[i]==value){
                valueIndex=i;
            }

            if(targetIndex!=-1&&valueIndex!=-1){
                int temp=arr[targetIndex];
                arr[targetIndex]=arr[valueIndex];
                arr[valueIndex]=temp;
            }
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        int target=40;
        int value=10;

        swapElements(arr, target);
        for(int result: arr){
            System.out.println(result);
        }
        System.out.println("using loop");
        swapUsingLoop(arr, target, value);
        for(int result:arr){
            System.out.println(result);
        }


    }

}

