
class Solution {
    public int maxProduct(int[] nums) {

        int n = nums.length;

        int maxProduct = nums[0];
        int minProduct = nums[0];

        int ans = nums[0];

        for (int i = 1; i < n; i++) {

            int curr = nums[i];

            int tempMax = maxProduct;
            int tempMin = minProduct;

            maxProduct = Math.max(curr,
                    Math.max(curr * tempMax, curr * tempMin));

            minProduct = Math.min(curr,
                    Math.min(curr * tempMax, curr * tempMin));

            ans = Math.max(ans, maxProduct);
        }

        return ans;
    }
}
