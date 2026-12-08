class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        long prefixSum = 0;
        long minDifference = Long.MAX_VALUE;
        int result = 0;

        for (int i = 0; i < nums.length; i++) {
            prefixSum += nums[i];

            long leftAverage = prefixSum / (i + 1);
            long rightAverage = 0;
            int rightCount = nums.length - i - 1;

            if (rightCount > 0) {
                rightAverage = (totalSum - prefixSum) / rightCount;
            }

            long difference = Math.abs(leftAverage - rightAverage);

            if (difference < minDifference) {
                minDifference = difference;
                result = i;
            }
        }

        return result;
    }
}
