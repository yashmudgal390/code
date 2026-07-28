package binarysearch;
public class binarysearch_Flor {
    public static int flor(int[]arr,int key){
        int start = 0; 
        int end= arr.length-1;
        if(key<arr[start]){
            return -1;
        }
        while(start <= end){
            int mid = start + (end-start)/2;
            if(arr[mid]<key){
                start = mid+1;
            }
            else if (arr[mid]>key){
                end = mid -1;
            }
            else{
                return mid;
            }
            
        }
        return end;
    }
    public static void main(String [] args){
        int arr[]={2,3,5,9,14,16,18};
        int key = 15;
        System.out.println("flor of the key is : "+  arr[flor(arr,key)]);
    }
}