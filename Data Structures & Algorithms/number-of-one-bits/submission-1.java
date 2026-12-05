class Solution {
    public int hammingWeight(int n) {
        int res = n & 1;

        while(n > 0) {
            n = n >> 1;
            res += n & 1;
        }
        return res;
    }
}
