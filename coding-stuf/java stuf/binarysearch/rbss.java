package binarysearch;

public class rbss {
    public boolean search(int[] nums, int target) {
        int pivot = findPivot(nums);
        if(pivot == -1){
            return bs(nums,target,0,nums.length-1) != -1;
        }
        if(nums[pivot]== target){
            return true;
        }
        if(target >= nums[0]){
            return bs(nums, target, 0, pivot - 1) != -1;
        }else{
            return bs(nums,target , pivot+1, nums.length-1) != -1;
        }
    }
    static int bs(int[]arr, int target, int start , int end){
        while(start <= end){

            int mid = start +(end -start)/2;
            
            if(arr[mid]== target){
                return mid;
            }
            if(arr[mid]> target){
                end = mid-1;
            }else{
                start = mid +1;
            }
        }
        return -1;
    }
    static int findPivot(int arr[]){
        int start = 0;
        int end = arr.length-1;
        while(start <= end){
            int mid = start + (end -start)/2;

            if(arr[mid] < arr[mid-1]){
                return mid-1;
            }
            if(arr[mid]> arr[mid+1]){
                return mid;
            }
            if(arr[mid]== arr[start] && arr[mid] == arr[end]){
                if(arr[start]>arr[start+1]){
                    return start;
                }
                start++;
                if(arr[end]<arr[end-1]){
                    return end-1;
                }
                end--;
            }
            else if(arr[start]<arr[mid] || (arr[start]== arr[mid] && arr[mid]> arr[end])){
                start = mid+1;
            }else{
                end = mid-1;
            }
        }
        return -1;
    }
    public static void main(String args[]){
        int arr[] = {4,5,6,7,0,1,2};
        int target = 0;
        rbss obj = new rbss();
        System.out.println(obj.search(arr,target));
    }
    
}
