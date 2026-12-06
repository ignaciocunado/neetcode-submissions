class Solution {
    public String longestPalindrome(String s) {
        if(s.length() == 1) {
            return s;
        }

        String res = "";
        int maxLength = 0;
        for(int i = 0; i < s.length(); i++) {
            int l = i;
            int r = i;

            while(l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
                if(r - l + 1 > maxLength) {
                    maxLength = r - l + 1;
                    res = s.substring(l, r + 1);
                }
                r++;
                l--;
            }

            l = i;
            r = i + 1;
            while(l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
                if(r - l + 1 > maxLength) {
                    maxLength = r - l + 1;
                    res = s.substring(l, r + 1);
                }
                r++;
                l--;
            }
        }

        return res;
    }
}
