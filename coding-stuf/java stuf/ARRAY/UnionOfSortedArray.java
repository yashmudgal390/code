package Array;
import java.util.ArrayList;
import java.util.List;


public class UnionOfSortedArray{
    public List<Integer> union(int arr1[],int arr2[]){
        List<Integer> result = new ArrayList<>();

        int n = arr1.length;
        int m = arr2.length;

        int i=0,j=0;
        while(i<n && j<m){
            int currentvalue ;
            if(arr1[i]<arr2[j]){
                currentvalue = arr1[i];
                i++;
            }else if(arr1[i]>arr2[j]){
                currentvalue = arr2[j];
                j++;
            }else{
                currentvalue = arr1[i];
                i++;
                j++;
            }

            if(result.size() ==0 || result.get(result.size()-1) != currentvalue){
                result.add(currentvalue);
            }
        }
        while(i<n){
            int currentvalue = arr1[i];
            if(result.size() ==0 || result.get(result.size()-1) != currentvalue){
                result.add(currentvalue);
            }
            i++;
        }
        while(j<m){
            int currentvalue = arr2[j];
            if(result.size() ==0 || result.get(result.size()-1) != currentvalue){
                result.add(currentvalue);
            }
            j++;
        }
        return result;
    }
    public static void main(String[]args){
        int arr1[]={1,2,3,4,5};
        int arr2[]={3,4,5,6,7};
        UnionOfSortedArray obj = new UnionOfSortedArray();
        List<Integer> result = obj.union(arr1,arr2);
        System.out.println("Union of two sorted arrays: " + result);


    }
}