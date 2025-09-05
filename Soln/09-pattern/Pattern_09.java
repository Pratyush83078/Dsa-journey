public class Pattern_09 {

    public static void main(String[] args) {
        pattern15(5);//30,17
    }

    static void pattern30(int n) {
        for (int row = 1; row <= n; row++) {
            int spaces=n-row;
            for(int j=0; j<spaces;j++){
                System.out.print("  ");
            }
            for (int cols = 0; cols < (2 * row) - 1; cols++) {
                System.out.print((cols<row) ? row-cols:(cols-row)+2);
                System.out.print(" ");
            }
            System.out.println();
        }
    }
    static void pattern31(int n) {
        int f=(n/2)+1;
        for (int row = 1; row <= n ; row++) {
            // System.out.print(f + " ");
            int c = (row > f) ? n - row +1 : row;
            for(int j=0;j<c-1;j++){
                System.out.print(f-j + " ");
            }
            for (int cols = 1; cols < n-((2*c)-2); cols++) {
                System.out.print(f-c+1 + " ");
            }
            for(int k=0;k<=c-1;k++){
                System.out.print(f-c+k+1+ " ");
            }
            System.out.println();
        }
    }
    static void pattern15(int n){
        for (int i = 1; i <= n; i++) {
           int c=(i>(n)/2) ? n-i : i; 
           for(int s=0; s<((n-1)/2)-c;s++){
            System.out.print(" ");
           }
           System.out.print("*");
           for(int j=0;j< (2*c)-3;j++){
                System.out.print(" ");
           }
           if(c!=1) System.out.print("*");
           System.out.println();
        }
    }
    static void patternK(int n) {
        for (int row = 1; row < n * 2; row++) {
            int c = (row > n) ? row - n + 1 : n - row + 1;
            for (int cols = 0; cols < c; cols++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
