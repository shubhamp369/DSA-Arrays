import java.util.ArrayList;
import java.util.List;

public class IntersectionOfSortedArray {
//    same logic that of unionOfSorted array

//    If arr1[i] < arr2[j]:
//            - Move i++.
//            - Why? The smaller element cannot match the current or any future element in the other sorted array.

//    If arr2[j] < arr1[i]:
//            - Move j++.
//            - Same reason.
//    If arr1[i] == arr2[j]:
//            - Add the element to the intersection.
//            - Move both pointers: i++, j++.

    public static List<Integer> intersectionArray(int arr1[], int arr2[]){
        List<Integer>intersection=new ArrayList<>();
        int i=0;
        int j=0;
        int m=arr1.length;
        int n=arr2.length;
        while(i<m&&j<n){
            if(arr1[i]<arr2[j]){
                i++;
            }
            else if(arr2[j]<arr1[i]){
                j++;
            }
            else{
               if(intersection.isEmpty()||intersection.get(intersection.size()-1)!=arr1[i]){
                   intersection.add(arr1[i]);
               }
                i++;
                j++;
            }
        }

        return intersection;
    }
    public static void main(String[] args) {
        int arr1[]={1, 2, 2, 3, 5};
        int arr2[]={1,2,7};
        List<Integer>result=intersectionArray(arr1,arr2);
        for(int r: result){
            System.out.println(r);
        }

    }
}
