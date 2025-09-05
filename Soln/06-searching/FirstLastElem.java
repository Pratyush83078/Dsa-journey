
import java.util.Arrays;



public class FirstLastElem{
    public static void main(String[] args) {
        int[] ascendArr = {3,4,5,9,9,9,9,9,20};
        int target= 9;
        System.out.print(Arrays.toString(searchRange(ascendArr,target)));
    }
    static int[] searchRange(int[] nums,int target){
        int t=binarySearch(nums, target, 0, nums.length-1);
        int[] r={binarySearch(nums,target,0, t),binarySearch(nums, target, t, nums.length-1)}; 
        
        return r;
    } 
    static int binarySearch(int[] arr, int target,int s,int e){
        int mid=s-(s-e)/2;
        while(s<=e){
            mid = s-(s-e)/2;
            if(arr[mid]<target){
                s=mid+1;
            }
            else{
                e=mid-1;
            }
        }
        if(arr[s]==target){return s;}
        return -1;
    }
    static int binarysearchLeft(int[] arr, int target,int s,int e){
        int mid=s-(s-e)/2;
        while(s<=e){
            mid = s-(s-e)/2;
             if (target > arr[mid]) {
                s = mid + 1;
            } else {
                e = mid - 1;
            }
        }
        if(arr[s]==target){return e;}
        return -1;
    }
}
