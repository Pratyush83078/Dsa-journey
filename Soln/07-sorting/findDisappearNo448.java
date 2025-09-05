import java.util.ArrayList;

public class findDisappearNo448 {
  public static void main(String[] args) {
    int[] nums = { 4, 3, 2, 7, 7, 2, 3, 1 };
    for (int i = 0; i < nums.length;) {
      // System.out.println(Arrays.toString(arr));
      if (nums[i] != i + 1 && nums[nums[i] - 1] != nums[i]) {
        swap_in_array(nums, i, nums[i] - 1);
      } else {
        i++;
      }
    }
    ArrayList<Integer> arr = new ArrayList<>();
    for (int i = 0; i < nums.length; i++) {
      if (nums[i] != i + 1) {
        arr.add(i + 1);
      }

    }
    System.out.println(arr);
  }

  static void swap_in_array(int[] arr, int index1, int index2) {
    int temp = arr[index1];
    arr[index1] = arr[index2];
    arr[index2] = temp;
  }

}
