class Solution {
    public int[] countBits(int n) {
        int[] res = new int[n + 1];

        for(int i = 0; i <= n; i++) {
            res[i] = hammingWeight(i);
        }

        return res;
    }

    private int hammingWeight(int n) {
        int res = n & 1;

        while(n > 0) {
            n = n >> 1;
            res += n & 1;
        }
        return res;
    }
}
