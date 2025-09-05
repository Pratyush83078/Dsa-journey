
public class MissingNo268 {

    public static void main(String[] args) {
        int[] arr = {3, 5, 7, 6, 1, 2, 0};
        System.out.print(no3(arr));
    }

    static int no3(int[] arr) {
        int i = 0;
        int missed = 0;
        while (i < arr.length) {
            if (arr[i] == 0) {
                missed = i + 1;
                i++;
                continue;
            }
            int correctIndex = arr[i] - 1;
            if (arr[i] != arr[correctIndex]) {
                swap(arr, i, correctIndex);
            } else {
                i++;
            }

        }
        return missed;
    }

    static int no2(int[] nums) {
        int sum = 0;
        int n = nums.length;
        int total = n * (n + 1) / 2;//sum of all natural no 0 to n
        for (int num : nums) {
            sum += num; //sum of all natural no 0 to n except missing no
        }
        return total - sum;
    }

    static int no1(int[] nums) {
        int missing = nums.length;
        int len = nums.length;
        for (int i = 0; i < len; i++) {
            missing ^= i ^ nums[i];//by xoring all no, 1^1=0, 2^0=2
        }
        return missing;
    }

    static void swap(int[] arr, int i1, int i2) {
        int temp = arr[i1];
        arr[i1] = arr[i2];
        arr[i2] = temp;
    }
}
