import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import static java.lang.IO.println;

class Solution {

    public boolean containsDuplicate(int[] nums) {  // Brute-force solution
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    return true;
                }
            }
        }
        return false;
        // Got TLE
    }

    public boolean containsDuplicate2(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            if (set.contains(num)) {
                return true;
            }
            set.add(num);
        }
        return false;
    }

    public boolean containsDuplicate3(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        for (int i = 0; i < n - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                return true;
            }
        }
        return false;
    }

    void main() {  // Local test
        int[] nums = {1, 2, 3, 1};
        println(containsDuplicate3(nums));
    }

}
