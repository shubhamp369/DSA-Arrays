public class MissingNumber {

    public static void missingNumber(int arr[]){
        int j=1;
        int i=0;
        while(i<arr.length&&j<arr.length){
            if(arr[j]-arr[i]!=1){
                System.out.println(arr[i]+1);
            }
            i++;
            j++;
        }

    }
    public static int[]sortElements(int arr2[]){
        int minIndex=0;
        for(int i=0;i<arr2.length-1;i++){
            minIndex=i;
            for(int j=i+1;j<arr2.length;j++){
                //swap
                if(arr2[j]<arr2[minIndex]){
                    minIndex=j;
                }

            }
            int temp=arr2[minIndex];
            arr2[minIndex]=arr2[i];
            arr2[i]=temp;
        }
        return arr2;
    }




    public static void main(String[] args) {
//    int arr[]={1, 2, 3, 5};
        int arr2[]={8, 2, 4, 5, 3, 7, 1};
        //selection sort
//        int minIndex=0;
//        for(int i=0;i<arr2.length-1;i++){
//            minIndex=i;
//            for(int j=i+1;j<arr2.length;j++){
//                //swap
//                if(arr2[j]<arr2[minIndex]){
//                    minIndex=j;
//                }
//
//            }
//            int temp=arr2[minIndex];
//            arr2[minIndex]=arr2[i];
//            arr2[i]=temp;
//        }
        for(int i=0;i<arr2.length;i++){
            System.out.println(arr2[i]);
        }
        System.out.println("sorted elements");
       int result[]=sortElements(arr2);
       for(int r:result){
           System.out.println(r);
       }
        System.out.println("missing number is ");
        MissingNumber.missingNumber(arr2);
    }
}
