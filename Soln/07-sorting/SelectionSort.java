import java.util.Arrays;
//swapping biggest or largest elem to extreme position and reducing 1 comparision after every completed internal loop  

public class SelectionSort{
    public static void main(String[] args) {
        
       int[] array={6,3,4,2};
       selection_sorting(array); 
       System.out.print(Arrays.toString(array));
    }
    static void selection_sorting(int[] arr){
        for(int i=0; i<arr.length;i++){
           BubbleSort.swap_in_array(arr, max_in_array(arr, arr.length-i), arr.length-i-1);
           
        }
    }
    static int max_in_array(int[] arr,int len){
        int max=0;
        for (int i = 0; i < len; i++) {
          if(arr[max]<arr[i]){
            max=i;
          }
        }
        return max; 
    }
}