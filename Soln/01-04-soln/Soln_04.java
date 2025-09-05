import java.util.ArrayList;

public class Soln_04{
    public static void main(String[] args) {
        //--- 1. largest between three number;
        // System.out.println(max(1,10,30));
        //--- 7. if a num prime or not;
        // System.out.print(prime(37));
        //--- 9. factorial; recursion method will see soon
        //System.out.println(factorial(5));
        //--- 12. Pythagorean triplet
        //printTriplets(20);
        // for (Integer[] array : returnTriplets(20)) {
        //     System.out.println(Arrays.toString(array));
        // }
        //--- 13. Print prime number between two given number;
        // for (int elem : primeRange(10, 100)) {
        //     System.out.print(elem + " ");
        // }
        //--- 14. Sum of first n natural number;
        // System.out.println(sigmaOf1stNaturalNum(2));
        //--- 15. palindrome;
        // System.out.println(palindrome(535)); 
        // float ans=0;
        // for (int i = 2; i < 10; i++) {
        //     if(i%2 !=0){
        //        ans+= i/factorial(i-1); 
        //     }
        //     System.out.println(factorial(i));
        // }
        
        // System.out.print(ans);
    }

    static int max(int a, int b, int c){
        int max=a;
        if (max<b){max=b;}
        if(max<c){max=c;}
        return max;
    }

    static boolean prime(int num){
        int inc=2;
        while(inc*inc <= num){//1st should be run only root times of the input;
            if(num%inc==0){
                return false;
            }inc +=1;
        }
        return true;
    }
    static ArrayList<Integer> primeRange(int from, int to){
        ArrayList<Integer> prime=new ArrayList<>();
        for (int i = from; i <= to; i++) {
            if (prime(i)){
                // System.out.print(i+" ");
                prime.add(i);
            }
        }
        return prime;
    }

    static long factorial(int n){
        long factorial=1;
        for (int i = 1; i <= n; i++) {
            factorial *=i;//factorial = factorial * i 
        }return factorial;
    }

    static boolean triplet(int a, int b, int c){
        // int x,y,z;x=a;y=b;z=c;
        // for (int i = 0; i < 3; i++) {
        //     if(x*x+y*y==z*z){
        //         return true;
        //     }else if(i==2){x=b;y=c;z=a;}
        //     else if(i==1){y=c;z=b;}
        // }
        return (a*a + b*b == c*c || a*a+c*c == b*b || b*b+c*c == a*a);
    }
    static java.util.ArrayList<Integer[]> returnTriplets(int sides){
        java.util.ArrayList <Integer[]> allTriplets=new java.util.ArrayList<>();
        // int[][] allTriplets=new int[3][3];
        if(sides<100){
        for (int i = 1; i < sides; i++) {
            for (int j = i+1; j < sides; j++) {
 
                for (int k = j+1; k < sides; k++) {
                    if(triplet(i, j, k)){allTriplets.add(new Integer[]{i,j,k});}
                }
            }
        }
        }
        return allTriplets;
    }
    static void printTriplets(int sides){
        // int[][] allTriplets=new int[3][3];
        if(sides<1000 && sides>0){
        for (int i = 1; i <= sides; i++) {
            for (int j = i+1; j <= sides; j++) {
                for (int k = j+1; k <= sides; k++) {
                    if(triplet(i, j, k)){System.out.println(i+", "+j+", "+k);}
                }
            }
        }
        }
        else{System.out.println("Hey bro, please don't do this, please bro!, please use less 200");}
    }

    static int sigmaOf1stNaturalNum(int n){
        int sum=0;
        for (int i=1; i<=n;i++){
            sum+=i;
        }
        return sum;
    }

    static boolean palindrome(int n){
        int reverse=0;
        int original=n;
        while(n>0){
            int rem=n%10;
            reverse =(reverse*10)+rem;
            n /=10;
        }
        return reverse==original;
    }
}