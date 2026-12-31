class Solution {
    public void moveZeroes(int[] nums) {

        int target = 0;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] != 0) {
                int temp = nums[i];
                nums[i] = nums[target];
                nums[target] = temp;

                target++;
            }
        }
    }
}