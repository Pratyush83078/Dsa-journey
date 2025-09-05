import java.util.Arrays;
class InsertionSort{
    public static void main(String[] args) {
       int[] array={3,4,5,9,3,-3,0};
       insertion_sorting(array); 
       System.out.print(Arrays.toString(array));
    }
    static void insertion_sorting(int[] arr){
        for(int i=0; i<arr.length-1;i++){
          for(int j=i+1; j>0; j--){
            if(arr[j]<arr[j-1]){
                BubbleSort.swap_in_array(arr, j, j-1);
            }else{
                break;
            }
          } 
           
        }
    }
    
}
