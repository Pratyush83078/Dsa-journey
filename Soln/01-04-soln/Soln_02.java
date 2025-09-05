// Fibonacci, armstrong, palindrome(string)
import java.util.Scanner;
public class Soln_02 {

    public static void main(String[] args) {
        //1. Write a program to print whether a number is even or odd, also take input from the user.
        //    System.out.println("Type a num to check even or odd");
           Scanner inp = new Scanner(System.in);
        //    int num1=inp.nextInt();
        //    if(num1%2==0){
        //        System.out.println("Even no");
        //    }    
        //    else{
        //        System.out.println("Odd no");
        //    }          
        
        //6. Input currency in rupees and output in USD.
        //  System.out.println("type amount in usd: ");
        //  int num2 = inp.nextInt();
        //  System.out.println(num2+" USD = "+ num2*83.95+ " Ruppees");

        //7. To calculate Fibonacci Series up to n numbers.
        // int num3=inp.nextInt();
        // int a=0,b=1;
        // int temp=b;
        // while (num3>0){
        //     temp = b
        //     b=a+b;
        //     a=temp;
        //     num3--; 
        //     System.out.println(a);
        // }

        //10. counting occurance
        // int num4=234348933;
        // int count=0;
        
        // while (num4>0){
        //     int lastNum4=num4%10;
        //     if (lastNum4==3){
        //         count++;
        //         // break;
        //     }                 
        //     num4 /=10;
        // }
        // System.out.println(num4);
        
        // Reversing the number;
        // int num5=2345489;
        // int rev=0;
        // while (num5>0) { 
        //     rev = rev*10 +(num5 % 10);
        //     // rev *= 10;
        //     num5 /= 10;
        // }
        // System.out.print(rev);

      inp.close();
    }
}

