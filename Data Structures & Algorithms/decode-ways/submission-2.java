class Solution {
    public int numDecodings(String s) {
        int n = s.length();
        int[] mem = new int[n];

        if(s.charAt(0) == '0') {
            mem[0] = 0;
        }
        else {
            mem[0] = 1;
        }
 
        if(s.length() < 2) {
            return mem[0];
        }
        

        for(int i = 1; i < n; i++) {
            mem[i] = 0;
            if(s.charAt(i) != '0') {
                mem[i] += mem[i - 1];
            }
            if(s.charAt(i - 1) != '0' && Integer.parseInt(s.substring(i - 1, i + 1)) <= 26) {
                mem[i] += (i >= 2) ? mem[i - 2] : 1;
            }
        }

        return mem[s.length() - 1];
    }
}