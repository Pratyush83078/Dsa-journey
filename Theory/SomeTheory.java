/* pass by value in objects, Primitives: 
    Strings and primitive datatypes are copy of the value of the variable are pass by value not reference ie address are passed (in parameter of any function) 
    Strings are immutable in java but arrays or any other objects aren't 
    Any objects(except strings),(copy of) reference(memory address) is passed by value... means on changing value in function actual value gets also changes.*/

public class SomeTheory {

    public static void main(String[] args) {
        // byte x=0;
        // do { 
        //    System.out.println(x); 
        //    x++;
        // } while (x<3);
        
        String hello="   Hello World      ";
        String test="just testing";
        String helloWithoutSpaces=hello.trim();
        char helloChar=hello.trim().charAt(0);
       
        System.out.print(helloChar); 
        System.out.print(helloWithoutSpaces+test);
        System.out.println(BinarySearch.orderAgnosticBS1D(new int[5],0)); 
    }
}
