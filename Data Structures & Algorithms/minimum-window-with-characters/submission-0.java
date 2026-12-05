class Solution {
    public String minWindow(String s, String t) {
        Map<Character, Integer> tCounts = new HashMap<>();

        for(char c : t.toCharArray()) {
            tCounts.put(c, tCounts.getOrDefault(c, 0) + 1);
        }

        int firstIndex = -1;
        for(int i = 0; i < s.length(); i++) {
            if(tCounts.containsKey(s.charAt(i))) {
                firstIndex = i;
                break;
            }
        }

        if(firstIndex == - 1 || firstIndex + t.length() > s.length()) {
            return "";
        }
        
        Map<Character, Integer> window = new HashMap<>();
        int left = firstIndex;
        int bestStart = 0;
        int bestLen = Integer.MAX_VALUE;
        for (int right = firstIndex; right < s.length(); right++) {
            window.merge(s.charAt(right), 1, Integer::sum);

            while (covers(window, tCounts)) {
                if (right - left + 1 < bestLen) {
                    bestLen = right - left + 1;
                    bestStart = left;
                }
                window.merge(s.charAt(left), -1, Integer::sum);
                left++;
            }
        }

        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestStart,   bestStart + bestLen);
    }

    private boolean covers(Map<Character, Integer> window, Map<Character, Integer> tCounts) {
        for (Map.Entry<Character, Integer> e : tCounts.entrySet()) {
            if (window.getOrDefault(e.getKey(), 0) < e.getValue()) {
                return false;
            }
        }
        return true;
    }
}
