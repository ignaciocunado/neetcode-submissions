class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) return false;

        Map<Character, Integer> counts = new HashMap<>();
        for (char c : s1.toCharArray()) {
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }

        int left = 0;
        for (int right = 0; right < s2.length(); right++) {
            char c = s2.charAt(right);
            counts.put(c, counts.getOrDefault(c, 0) - 1);

            while (counts.get(c) < 0) {
                char out = s2.charAt(left);
                counts.put(out, counts.get(out) + 1);
                left++;
            }

            if (right - left + 1 == s1.length()) return true;
        }
        return false;
    }
}