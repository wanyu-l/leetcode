package Math;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {

    // 1. Two Sum
    public static int[] twoSum(int[] nums, int target) {
        int[] res = new int[2];
        // value, index
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(target - nums[i])) {
                res[0] = map.get(target - nums[i]);
                res[1] = i;
                return res;
            } else {
                map.put(nums[i], i);
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int[] testCase_1 = new int[]{2, 7, 11, 15};
        System.out.println(Arrays.toString(twoSum(testCase_1, 9)));
        int[] testCase_2 = new int[]{3, 2, 4};
        System.out.println(Arrays.toString(twoSum(testCase_2, 6)));
        int[] testCase_3 = new int[]{3, 3};
        System.out.println(Arrays.toString(twoSum(testCase_3, 6)));
    }
}
