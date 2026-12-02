

import java.util.Scanner;



public class K_RotateByElement{
    public static void reverseArray(int arr[], int start, int end){
        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }


    }
    public static int[] rotateArray(int arr[], String direction,int k){
        int n=arr.length;
        if(n==0||k==0)
            return arr;
        k=k%n;
        if(direction.equalsIgnoreCase("left")){
            reverseArray(arr,0,k-1 );
            reverseArray(arr,k,n-1);
            reverseArray(arr, 0, n-1);
        }
        else if(direction.equalsIgnoreCase("right")){
            reverseArray(arr, 0, n-1);
            reverseArray(arr, 0, k-1);
            reverseArray(arr, k, n-1);
        }
        return arr;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int arr[]={1, 2, 3, 4, 5, 6, 7};
        System.out.println("select direction to rotate array");
        String direction=sc.next();
        System.out.println("enter integer value for k");
        int k=sc.nextInt();
        int result[]=rotateArray(arr, direction,k );
        System.out.println("After rotation");
        for(int r:result){
            System.out.println(r);
        }


    }

}



