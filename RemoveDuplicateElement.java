public class RemoveDuplicateElement {
    public static int removeDuplicate(int[] arr){
        int i=0;
        int j=1;
        if(arr.length==0){
            return 0;
        }
        for(j=1;j<arr.length;j++){
            if(arr[i]!=arr[j]){
                i++;
                arr[i]=arr[j];
            }
        }
        return i+1;
    }
    public static void main(String[] args) {
//        int arr[]={0,0,1,1,1,2,2,3,3,4,5};
        int[] arr={1,0,2,0,4};
        int k=removeDuplicate(arr);
        for(int x=0;x<k;x++){
            System.out.println(arr[x]);
        }


    }
}
