public class CeilAndFloor{

    public static void main(String[] args) {
        int[] ascendArr = {1, 3, 4, 5, 8, 9, 33, 223, 433};
        // int[] sameArr=new int[3];//[0,0,0];if {}//empty arr
        // int[] emptyArr={};
        // int[] descendArr={33,22,11,10,3,-1,3};
        int target = 6;
        System.out.println(floor(ascendArr, target));
        System.out.println(ceil(ascendArr, target));
        // System.out.print(squareRoot(36));

    }

    static int floor(int[] arr, int target) {
        if (arr.length == 0) {
            System.out.print("Please, give a valid array not empty one: error ");
            return -1;
        }
        int start = 0;
        int end = arr.length - 1;
        int middle = start + (-start + end) / 2;//int part of middle one as s+e can be very large;
        if (arr[start] == arr[end] && target == arr[start]) {
            System.out.print("All elems are same, min Index: ");
            return 0;
        }

        boolean isAscend = arr[end] > arr[start];//as 1st and 2nd can be same there 1st and last;

        while (end >= start) {
            middle = start + (end - start) / 2;
            if (arr[middle] == target) {
                return middle;
            }
            if (isAscend) {
                if (target > arr[middle]) {
                    start = middle + 1;
                } else {
                    end = middle - 1;
                }
            } else {
                if (target < arr[middle]) {
                    start = middle + 1;
                } else {
                    end = middle - 1;
                }
            }
        }
        return end;
    }

    //returns greater than or equal to (>=) the given target number
    static int ceil(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;
        while (end >= start) {
            int middle = start + (end - start) / 2;
            if (arr[middle] == target) {
                return middle;
            }
            // if (isAscend) {
                if (target > arr[middle]) {
                    start = middle + 1;
                } else {
                    end = middle - 1;
                }
                else {
                    if (target < arr[middle]) {
                    start = middle + 1;
                    } else {
                    end = middle - 1;
                     }
                }
        }
        return start;
    }
    
}
