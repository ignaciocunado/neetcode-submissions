public class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dq = new ArrayDeque<>();
        int[] output = new int[nums.length - k + 1];

        for (int i = 0; i < nums.length; i++) {
            if (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }
            while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[i]) {
                dq.pollLast();
            }
            dq.offerLast(i);
            if (i >= k - 1) {
                output[i - k + 1] = nums[dq.peekFirst()];
            }
        }
        return output;
    }
}


// class Solution {
    // public int[] maxSlidingWindow(int[] nums, int k) {
    //     int n = nums.length;
    //     int steps = n - k + 1;
    //     int[] res = new int[steps];

    //     for(int i = 0; i < k; i++) {
    //         res[0] = Math.max(res[0], nums[i]);
    //     }

    //     int currentMax = res[0];
    //     int right = k;
    //     int left = 0;
    //     while(right < n) {
    //         int enters = nums[right++];
    //         int leaves = nums[left++];

    //         if(leaves)
    //     }

    //     return res;
    // }
// }
