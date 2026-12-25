class Solution {
    public int maxSum(int[] nums) {
        int[] maxValues = new int[10];
        Arrays.fill(maxValues, -1);

        int ans = -1;

        for (int num : nums) {
            int largestDigit = 0;
            int temp = num;

            while (temp > 0) {
                largestDigit = Math.max(
                    largestDigit, temp % 10
                );
                temp /= 10;
            }

            if (maxValues[largestDigit] != -1) {
                ans = Math.max(
                    ans, num + maxValues[largestDigit]
                );
            }

            maxValues[largestDigit] = Math.max(
                maxValues[largestDigit], num
            );
        }

        return ans;
    }
}
