package Array;

public class findNumbersSTRIVER {
    // 1. Return type changed from int to int[]
    public static int[] findNumber(int nums[]) {
        int n = nums.length;
        int xor = 0;

        for (int i = 0; i < n; i++) {
            xor = xor ^ nums[i];
            xor = xor ^ (i + 1);
        }

        int bitno = 0;
        while (true) {
            if ((xor & (1 << bitno)) != 0) {
                break;
            }
            bitno++;
        }

        int zero = 0, one = 0;

        // Partition array elements by bitno
        for (int i = 0; i < n; i++) {
            if ((nums[i] & (1 << bitno)) != 0) {
                one = one ^ nums[i];
            } else {
                zero = zero ^ nums[i];
            }
        }

        // 2. Partition numbers from 1 to n (not 0 to n - 1)
        for (int i = 1; i <= n; i++) {
            if ((i & (1 << bitno)) != 0) {
                one = one ^ i;
            } else {
                zero = zero ^ i;
            }
        }

        // 3. Finish counting first, then return {repeating, missing}
        int count = 0;
        for (int i : nums) {
            if (i == zero) count++;
        }

        if (count == 2) {
            return new int[]{zero, one};
        }
        return new int[]{one, zero};
    }

    public static void main(String[] args) {
        int nums[] = { 3, 1, 2, 5, 3 };
        int[] result = findNumber(nums);
        System.out.println("Repeating number: " + result[0]);
        System.out.println("Missing number: " + result[1]);
    }
}