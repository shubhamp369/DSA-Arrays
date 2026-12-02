public class NumberAppearOnce {
    public static int NumberAppearOnceBruteForce(int arr[]){
        for(int i=0;i<arr.length;i++){
            int count=0;
          int  element=arr[i];
            for(int j=0;j<arr.length;j++){
                if(arr[j]==element){
                    count++;
                }

            }
            if(count==1)
               return element;
        }
        // fallback, won't be hit if array has a single element
       return -1;
    }
    public static int NumberAppearOnceOptimal(int arr[]){
        //valid sol for number appear once and other number twice
        int xor=0;
      for(int num:arr){
          xor^=num;

      }
        return xor;
    }
    public static void main(String[] args) {
        int arr[]={4,1,2,1,2};
//        int arr[]={2,2,1};
//        int arr[]={4,1,2,1,2,2,1};

        System.out.println(NumberAppearOnceBruteForce(arr));
        System.out.println("optimal solution "+ NumberAppearOnceOptimal(arr));
    }
}
