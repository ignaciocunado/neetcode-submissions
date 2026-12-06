class Solution {
    public int majorityElement(int[] nums) {
        int c = 0;
        int v = Integer.MAX_VALUE;
        for(int i : nums) {
            if (c == 0) {
                v = i;
                c = 1;
            }
            else if (v == i) {
                c++;
            }
            else {
                c--;
            }
        }

        return v;
    }
}