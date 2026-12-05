class Solution {
    public void moveZeroes(int[] nums) {
        int w = 0;
        int n = nums.length;
        for (int r = 0; r < n; r++) {
            if(nums[r] != 0) {
                swap(nums,w,r);
                w++;
            }
        }
        
    }
    public void swap(int[] nums, int l , int r) {
        int temp = nums[l];
        nums[l] = nums[r];
        nums[r] = temp;
    }
}