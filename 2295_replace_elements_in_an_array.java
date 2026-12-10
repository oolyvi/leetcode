class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> positions = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            positions.put(nums[i], i);
        }

        for (int[] operation : operations) {
            int oldValue = operation[0];
            int newValue = operation[1];
            int index = positions.get(oldValue);

            nums[index] = newValue;

            positions.remove(oldValue);
            positions.put(newValue, index);
        }

        return nums;
    }
}
