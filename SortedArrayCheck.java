public class SortedArrayCheck {
    public static boolean sortCheckBruteforce(int arr[]){
        //{1,2,3,4,5};
        //{1,2,3,5,4};
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++) {
                if (arr[j] < arr[i]) {
                    return false;
                }

            }
        }
        return true;

    }
    public static boolean sortCheckOptimal(int arr[]){
        for(int i=1;i<arr.length;i++){
            if(arr[i-1]>arr[i]){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
//        int arr[]={1,2,3,5,4};
//        int arr[]={5,4,6,7,8};
        System.out.println(sortCheckOptimal(arr));
        System.out.println(sortCheckBruteforce(arr));
    }
}
