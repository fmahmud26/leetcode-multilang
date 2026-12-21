class Solution {

    public int[] productExceptSelfBruteForce(int[] nums) {  // Brute-force solution
        int size = nums.length;
        int[] res = new int[size];

        for (int i = 0; i < size; i++) {
            res[i] = 1;
            for (int j = 0; j < size; j++) {
                if (i != j) {
                    res[i] *= nums[j];
                }
            }
        }
        return res;  // TLE
    }

    public int[] productExceptSelf(int[] nums) {
        int size = nums.length;
        int[] answer = new int[size];

        int prefix = 1;
        for (int i = 0; i < size; i++) {
            answer[i] = prefix;
            prefix *= nums[i];
        }

        int suffix = 1;
        for (int i = size - 1; i >= 0; i--) {
            answer[i] *= suffix;
            suffix *= nums[i];
        }

        return answer;
    }

    void main() {
        int[] nums = {-1, 1, 0, -3, 3};
        int[] results = productExceptSelf(nums);
        for (int i : results) {
            System.out.print(i + " "); // Just for test
        }
        System.out.println();
    }

}