package binarysearch;

public class RotationCount {

    public static void main(String[] args) {
        int []arr = {1,2,3,4,5,6,7};    
        System.out.println("Rotated elements: "+(findPivit(arr) +1));
    }

    static int findPivit(int[]arr){
        int start = 0; 
        int end = arr.length-1;

        while(start < end){
            int mid = start + (end - start)/2;

            if(arr[mid] < arr[mid -1]){
                return mid -1;
            }
            if(arr[mid] > arr[mid +1]){
                return mid;
            }
            if(arr[mid] <= arr[start]){
                end = mid -1;
            }
            else{
                start = mid + 1;
            }
        }
        return -1;
    }
    
}
