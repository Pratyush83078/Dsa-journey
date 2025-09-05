public class PeakOfMountain{
    public static void main(String[] args) {
        int[] arr= {3,1333,3,3};
        // System.out.println(max(arr));
        System.out.print(nextGreatestLetter(new char[]{'c','f','j'}, 'g'));
    }
    static int max(int[] arr){
        int start = 0,start2=0; 
        int end = arr.length-1,end2=end;
        int middle1 = start-(start-end)/2;
        int middle2 = middle1;
        while (start<end){
            if(arr[middle1]<arr[middle1+1] && arr[middle1]>arr[middle1-1]){
                start=middle1;
                middle1=start-(start-end)/2;
            } 
            else{
                if (arr[middle1] < arr[middle1 + 1]) {
                    return arr[middle1 + 1];
                }
                else if(arr[middle1-1]>arr[middle1]){
                    return arr[middle1-1];
                }
                else{
                    return arr[middle1];
                }
            }
            
            if(arr[middle2]<arr[middle2+1] && arr[middle2]>arr[middle2-1]){
                end2=middle2;
                middle2=start2-(start2-end2)/2;
            } 
            else{
                if (arr[middle2] > arr[middle2 + 2]) {
                    return arr[middle2 + 1];
                }
                else if(arr[middle2-1]>arr[middle2]){
                    return arr[middle2-1];
                }
                else{
                    return arr[middle2];
                }
            }
        }
        return 5;
    }
    static char nextGreatestLetter(char[] letters, char target) {
       int start=0;
       int end = letters.length-1;
        int middle= start-(start-end)/2;
        while(start<=end){
            middle= start-(start-end)/2;
            if(letters[middle]<=target){
                start=middle+1;
            }
            else if(letters[middle]>target){
                end=middle-1;
            }
            
        }
       if(start>=letters.length-1 || end<0){
        return letters[0];
       }
       if(letters[start]==target){
       return letters[end];}
       return letters[start];
    
    }
    



}