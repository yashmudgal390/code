package binarysearch;

public class RBS{
    public static void main (String []args){
        int []arr = {4,5,6,7,0,1,2};
        int []dupArr = {2,2,2,2,7,2,2,2};
        System.out.println(findPivot(arr));
        System.out.println(findPivotWithDuplicates(dupArr));
        int pivot = findPivot(arr);
        if(pivot == -1){
            System.out.println(binarySearch(arr,0,0,arr.length-1));
        }
        else{
            System.out.println(binarySearch(arr,0,0,pivot));
            System.out.println(binarySearch(arr,0,pivot+1,arr.length-1));
        }
    }
    static int binarySearch(int []arr, int target , int start , int end){
        while(start <= end){
            int mid = start + ( end - start )/2;
            if(arr[mid] == target){
                return mid;
            }
            else if(arr[mid] < target){
                start = mid + 1;
            }
            else{
                end = mid - 1;
            }
        }
        return -1;
    }
    static int findPivot(int []arr){
        int start= 0; 
        int end = arr.length -1;
        while(start < end){
            int mid = start + ( end - start )/2;

            if(arr[mid]<arr[mid -1]){
                return mid -1;
            }
            if(arr[mid] > arr[mid+1]){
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
    static int findPivotWithDuplicates(int []arr){
        int start= 0; 
        int end = arr.length -1; 

        while(start < end){
            int mid = start +(end -start )/2;

            if( arr[mid]<arr[mid-1]){
                return mid-1;
            }
            if( arr[mid] > arr[mid+1]){
                return mid;
            }
            if(arr[mid] == arr[start] && arr[mid] == arr[end]){

                if(arr[start] > arr[start +1]){
                    return start;
                }
                start++;
                if(arr[end] < arr[end -1]){
                    return end -1;
                }
                end--;
            }
            else if(arr[start]< arr[mid] || (arr[mid]== arr[start] && arr[mid]> arr[end])){
                start = mid + 1;
            }
            else{
                end = mid -1;
            }
        }
        return -1;
    }
}