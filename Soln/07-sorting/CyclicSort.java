import java.util.Arrays;

public class CyclicSort{
    public static void main(String[] args) {
       int[] arr={3,5,2,1,4};
       //cyclic_sorting(arr);
       sort(arr);
       System.out.println(Arrays.toString(arr)); 
    }
    static void sort2(int[] arr){
         for (int i = 0; i < arr.length;) {
            //System.out.println(Arrays.toString(arr));
            if(arr[i] != i+1){BubbleSort.swap_in_array(arr, i, arr[i]-1);} //this code has a problem && nums[nums[i] - 1] != nums[i]
            else{i++;}
         }    
    }
    static void sort3(int[] nums){
        for (int i = 0; i < nums.length; i++) {
            while (nums[i] != nums[nums[i] - 1]) {
                BubbleSort.swap_in_array(nums, i, nums[i] - 1);
            }
        }

    }
    static void sort(int[] arr){
        int i=0;
        while(i<arr.length){
           int correctIndex=arr[i]-1; 
          // System.out.println(i);
           if(arr[i] != arr[correctIndex]){
               BubbleSort.swap_in_array(arr,i,correctIndex);
           }
           else{
            i++;
           }
        }
    }
}