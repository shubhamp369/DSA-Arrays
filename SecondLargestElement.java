public class SecondLargestElement {    public static int secondLargestElementBruteForce(int arr[]){
    int secondLargest = 0;
    for(int i=0;i<arr.length;i++){
        secondLargest=arr[arr.length-3];
    }
    return secondLargest;
}
    public static void main(String[] args) {
        int arr[]={1, 2, 4, 7, 7, 5};
        for(int i=1;i<arr.length;i++){
            int key=arr[i];
            int j=i-1;
            while(j>=0&&arr[j]>key){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=key;

        }
        for(int a: arr){
            System.out.println(a);
        }
        System.out.println("secondlargest element "+ secondLargestElementBruteForce(arr));
    }

}