package Array;
import java.util.ArrayList;
import java.util.List;

public class IntersectionArray {
    public static List<Integer> intersection(int arr1[],int arr2[]){
        List<Integer> result = new ArrayList<>();
        int n = arr1.length;
        int m = arr2.length;
        int i=0,j=0;
        while(i<n && j<m){
            if(arr1[i]<arr2[j]){
                i++;
            }
            if(arr1[i]>arr2[j]){
                j++;
            } else {
                if(result.size()==0 || result.get(result.size()-1) != arr1[i]){
                    result.add(arr1[i]);
                }
                i++;
                j++;
            }
        }
        return result;
    }
    public static void main(String[]args){
        int arr1[]={1,2,3,4,5};
        int arr2[]={3,4,5,6,7};
        List<Integer> result = intersection(arr1,arr2);
        System.out.println("Intersection of two sorted arrays: " + result);
    }
}
