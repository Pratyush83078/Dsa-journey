// literal a literal is a fixed value assigned directly to a variable in the code. it represents constant data; like 10 int literal , null 
public class basics{
    public static void main(String[] args) {
        int a;//a has been declared; 
        a=10;//a=initialized , primitive datatypes are stored in stack ie both (a,10)

        int[] arr;// declaration of arr in stack memory((arr)ref of obj) , during compile time (before runtime)(compile time=source code in byte code);
        arr=new int[4];// intialization of arr obj, ie [0,0,0,0] by default value all elements are stored in heap but they have no ref (unlike obj) so default value is 0; 
        arr[0]=3; //and so on ;
        String[] arr2=new String[3];// ref arr2(obj (ref)) stores in stack but its value stores in heap as told above in int arr, but they stores ref of obj means if no obj is assigned to ref then it throughs null literal (default value of obj(ref)) [null, null, null] by default.





    }
}