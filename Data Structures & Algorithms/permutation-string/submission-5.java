class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n = s1.length();
        if (n > s2.length()) return false;

        Map<Character, Integer> counts = new HashMap<>();
        Map<Character, Integer> counts2 = new HashMap<>();
        for (int i = 0; i < n; i++) {
            char c = s1.charAt(i);
            char d = s2.charAt(i);
            counts.put(c, counts.getOrDefault(c, 0) + 1);
            counts2.put(d, counts2.getOrDefault(d, 0) + 1);
        }
        if (counts.equals(counts2)) return true;

        for (int left = 0; left < s2.length() - n; left++) {
            char out = s2.charAt(left);
            char in = s2.charAt(left + n);

            counts2.put(in, counts2.getOrDefault(in, 0) + 1);
            counts2.put(out, counts2.get(out) - 1);
            if (counts2.get(out) == 0) counts2.remove(out);

            if (counts.equals(counts2)) return true;
        }
        return false;
    }
}