class Solution {
    public boolean isHappy(int n) {
        int res = n;
        Set<Integer> seen = new HashSet<>();

        while(res != 1) {
            res = getRes(res);

            if(seen.contains(res)) {
                return false;
            }

            seen.add(res);
        }

        return true;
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
