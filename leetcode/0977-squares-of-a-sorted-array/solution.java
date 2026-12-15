class Solution {
    public int[] sortedSquares(int[] nums) {

        int[] ans = new int[nums.length];

        int left = 0;
        int right = nums.length - 1;
        int index = nums.length - 1;

        while (left <= right) {

            int lside = nums[left] * nums[left];
            int rside = nums[right] * nums[right];

            if (lside > rside) {
                ans[index] = lside;
                left++;
            } else {
                ans[index] = rside;
                right--;
            }

            index--;
        }

        return ans;
    }
}
