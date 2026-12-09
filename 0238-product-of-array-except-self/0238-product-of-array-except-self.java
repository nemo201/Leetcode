class Solution {
    public int[] productExceptSelf(int[] nums) {
        int total = 1;
        int zeros = 0;
        int n = nums.length;
        int[] ans = new int[n];

        for (int num : nums) {
            if (num == 0) {
                zeros++;
                continue;
            }
            total *= num;
        }

        if (zeros > 1) {
            return ans;
        }

        if (zeros == 1) {
            for (int i = 0; i < n; i++) {
                if (nums[i] == 0) {
                    ans[i] = total;
                } else {
                    ans[i] = 0;
                }
            }
        } else {
            for (int i = 0; i < n; i++) {
                ans[i] = total / nums[i];
            }
        }
        return ans;
    }
}