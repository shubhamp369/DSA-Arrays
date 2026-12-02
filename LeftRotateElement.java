public class LeftRotateElement {
    public static int[]leftRotate(int arr[]){
        int leftElement=arr[0];
        for(int i=1;i<arr.length;i++){
            arr[i-1]=arr[i];
        }
        arr[arr.length-1]=leftElement;
    return arr;
    }
    public static void main(String[] args) {
        int arr[]={1, 2, 3, 4, 5};
        int result[]=leftRotate(arr);
        for(int r:result){
            System.out.println(r);
        }
    }
}
