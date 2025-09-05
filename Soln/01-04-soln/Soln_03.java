
public class Soln_03 {

    public static void main(String[] args) {
        // System.out.print("input a number: ");
        int[] arr = {1, 2, 3, 4, 5};
        // Scanner inp = new Scanner(System.in);
        //int num = inp.nextInt();
        //--- 1. Factorial Program In Java
        // System.out.println(num + "! = " + factorial(num));
        //--- 14. Armstrong Number 
        //  System.out.println(armstrong(num));
        for (int i = 2; i < 1000; i++) {
            if (armstrong(i)) {
                System.out.println(i);
            }
        }
        //--- 27. Swap and Reverse array;
        /* for (int i = 0; i < arr.length / 2; i++) {
            swap(arr, i, arr.length - 1 - i);
        }
        System.out.println(Arrays.toString(arr)); */
        // 29. Max in array;
        //   System.out.println(max(arr));
        // inp.close();
    }

    static int factorial(int num) {
        int factorial = 1;
        if (num < 0) {
            num = -num;
        } else if (num > 27) {
            return 0;
        }
        for (int i = 2; i <= num; i++) {
            factorial *= i;
        }
        return factorial;
    }

    static boolean armstrong(int n) {
        int match = 0;
        int originalNo = n;
        while (n > 0) {
            int ld = n % 10;
            int cube = ld * ld * ld;
            match += cube;
            n /= 10;
        }       
        return match == originalNo;
    }

    static void swap(int[] arr, int i1, int i2) {
        int temp = arr[i1];
        arr[i1] = arr[i2];//1,3,3,4
        arr[i2] = temp;
    }

    static int max(int[] arr) {
        int max = 0;
        for (int elem : arr) {
            if (max < elem) {
                max = elem;
            }
        }
        return max;
    }

}
