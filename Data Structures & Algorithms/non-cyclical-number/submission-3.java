class Solution {
    // public boolean isHappy(int n) {
    //     int res = n;
    //     Set<Integer> seen = new HashSet<>();

    //     while(res != 1) {
    //         res = getRes(res);

    //         if(seen.contains(res)) {
    //             return false;
    //         }

    //         seen.add(res);
    //     }

    //     return true;
    // }

    public boolean isHappy(int n) {
        int slow = n;
        int fast = getRes(n);

        while (fast != 1 && slow != fast) {
            slow = getRes(slow);
            fast = getRes(getRes(fast));
        }

        return fast == 1;
    }

    private int getRes(int n) {
        String s = "" + n;
        int res = 0;

        for(int i = 0; i < s.length(); i++) {
            res += Math.pow(Integer.parseInt(s.substring(i, i + 1)), 2);
        }

        return res;
    }
}
