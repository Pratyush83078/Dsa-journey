import java.util.Arrays;

//by swapping consecutive element in an arr
public class BubbleSort {
  public static void main(String[] args) {
    int[] array = { 6, 3, 4, 2 };
    bubble_sorting(array);
    System.out.print(Arrays.toString(array));
  }

  static void bubble_sorting(int[] arr) {
    boolean sorted;
    for (int i = 0; i < arr.length; i++) {
      sorted = true;
      for (int j = 1; j < arr.length - i; j++) {
        if (arr[j - 1] > arr[j]) {
          swap_in_array(arr, j - 1, j);
          sorted = false;
        }
      }
      if (sorted) {
        break;
      }
    }
  }

  static void swap_in_array(int[] arr, int index1, int index2) {
    int temp = arr[index1];
    arr[index1] = arr[index2];
    arr[index2] = temp;
  }
}
