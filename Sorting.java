public class Sorting {
    public static int[] insertionSort(int arr[]){
        int j=0;
        int key=0;
        for(int i=0;i<arr.length;i++){
             key=arr[i];
             j=i-1;
            while(j>=0&&arr[j]>key){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=key;
        }
        return arr;
    }
    public static int[] selectionSort(int arr[]){
        for(int i=0;i<arr.length-1;i++){
            int minIndex=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]<arr[minIndex]){
                    minIndex=j;
                }
            }
            //swap
            int temp=arr[minIndex];
            arr[minIndex]=arr[i];
            arr[i]=temp;
        }
        return arr;
    }
    public static void main(String[] args) {
            int arr[]={1,2,3,4,4,6};
        int resultInsertion[]=insertionSort(arr);
        System.out.println("sort using Insertion sort");
        for(int r:resultInsertion){
            System.out.println(r);
        }
        System.out.println("sort using selection sort");
        int resultSelection[]=selectionSort(arr);
       for(int r: resultSelection){
           System.out.println(r);}
}
}