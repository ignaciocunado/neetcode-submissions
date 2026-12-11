class Solution {
    public boolean canJump(int[] nums) {
        int isReachable = nums.length - 1;
        for(int i = nums.length - 1; i >= 0; i--) {
            if(i + nums[i] >= isReachable) {
                isReachable = i;
            }
        }

        if(isReachable == 0) {
            return true;
        }

        return false;
    }


    // Naive
    // private boolean helper(int[] nums, int from) {
    //     if(from >= nums.length - 1) {
    //         return true;
    //     }
    //     if(nums[from] == 0) {
    //         return false;
    //     }

    //     boolean can = false;
    //     for (int i = 1; i <= nums[from]; i++) {
    //         can = can || helper(nums, from + i);
    //     }

    //     return can;
    // }
}
