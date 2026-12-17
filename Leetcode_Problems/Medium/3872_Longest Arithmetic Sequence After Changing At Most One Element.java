class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        left[1] = 2;
        int ans = 2;

        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
            ans = Math.max(ans, left[i]);
        }

        if (ans == n) {
            return n;
        }

        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        ans = Math.max(ans, Math.max(right[1] + 1, left[n - 2] + 1));

        for (int i = 1; i < n - 1; i++) {
            ans = Math.max(ans, Math.max(left[i - 1] + 1, right[i + 1] + 1));

            int gap = nums[i + 1] - nums[i - 1];
            if (gap % 2 == 0) {
                int diff = gap / 2;
                int mergedLen = 3;

                if (i - 2 >= 0 && nums[i - 1] - nums[i - 2] == diff) {
                    mergedLen += left[i - 1] - 1;
                }
                if (i + 2 < n && nums[i + 2] - nums[i + 1] == diff) {
                    mergedLen += right[i + 1] - 1;
                }

                ans = Math.max(ans, mergedLen);
            }
        }

        return ans;
    }
}
