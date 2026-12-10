class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int i : nums) {
            pq.add(i);
        }

        k = nums.length - k;

        while(k > 0) {
            pq.poll();
            k--;
        }

        return pq.poll();
    }
}
