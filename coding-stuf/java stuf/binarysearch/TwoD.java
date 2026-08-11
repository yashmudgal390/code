package binarysearch;

public class TwoD {

    public static void main(String[] args) {
        int [][]arr = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};
        int target = 11;
        int []ans = search(arr, target);
        System.out.println("Target found at: " + ans[0] + " " + ans[1]);
    }

    // Standard binary search in a specific row between colst and colend
    static int[] bs(int[][] arr, int target, int row, int colst, int colend) {
        while (colst <= colend) {
            int mid = colst + (colend - colst) / 2;
            if (arr[row][mid] == target) {
                return new int[]{row, mid};
            }
            if (arr[row][mid] < target) {
                colst = mid + 1;
            } else {
                colend = mid - 1;
            }
        }
        return new int[]{-1, -1};
    }

    static int[] search(int[][] arr, int target) {
        int rows = arr.length; 
        int cols = arr[0].length; // Total columns
        int col = cols - 1;       // Last column index

        // If there's only one row, just do a normal binary search on that row
        if (rows == 1) {
            return bs(arr, target, 0, 0, col);
        }

        int rowst = 0;
        int rowend = rows - 1;
        int midcol = cols / 2; // FIXED: use 'cols / 2' instead of 'col / 2' to avoid off-by-one errors

        // Run the loop until 2 rows are remaining
        while (rowst < rowend - 1) {
            int mid = rowst + (rowend - rowst) / 2;
            if (arr[mid][midcol] == target) {
                return new int[]{mid, midcol};
            }
            if (arr[mid][midcol] < target) {
                rowst = mid;
            } else {
                rowend = mid;
            }
        }

        // Now we have two rows left: rowst and rowst + 1
        // Check if target is in the midcol of these two rows
        if (arr[rowst][midcol] == target) {
            return new int[]{rowst, midcol};
        }
        if (arr[rowst + 1][midcol] == target) {
            return new int[]{rowst + 1, midcol};
        }

        // Search in 1st half of rowst (left of midcol)
        if (target <= arr[rowst][midcol - 1]) {
            return bs(arr, target, rowst, 0, midcol - 1);
        }
        // Search in 2nd half of rowst (right of midcol)
        // FIXED: Added bounds check to ensure midcol + 1 is valid
        if (midcol + 1 <= col && target >= arr[rowst][midcol + 1]) {
            return bs(arr, target, rowst, midcol + 1, col);
        }
        // Search in 1st half of rowst + 1 (left of midcol)
        if (target <= arr[rowst + 1][midcol - 1]) {
            return bs(arr, target, rowst + 1, 0, midcol - 1);
        }
        // Otherwise, search in 2nd half of rowst + 1 (right of midcol)
        return bs(arr, target, rowst + 1, midcol + 1, col);
    }
}