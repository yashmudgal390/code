package binarysearch;
public class ceiling {
    public static int ceiling(int arr[],int key){
        int start = 0;
        int end = arr.length-1;
        if(key>arr[end]){
            return -1;
        }
        while(start<=end){
            int mid = start + (end-start)/2;
            if(arr[mid]>key){
                end = mid-1;
            }

            
            else if(arr[mid]<key){
                start = mid+1;
            }
            else{
                return mid;
            }
        }
        return start;
    }
    public static void main(String args[]){
        int arr[]={2,3,5,9,14,16,18};
        int key = 15;
        System.out.println("ceiling of the key is : "+  arr[ceiling(arr,key)]);
    }
}