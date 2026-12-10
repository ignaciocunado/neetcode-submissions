class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> words = new HashSet<>(wordList);
        if (!words.contains(endWord)) return 0;

        Queue<String> q = new ArrayDeque<>();
        q.offer(beginWord);
        words.remove(beginWord);

        int length = 1;

        while (!q.isEmpty()) {
            int size = q.size();
            for (int k = 0; k < size; k++) {
                char[] cur = q.poll().toCharArray();

                for (int i = 0; i < cur.length; i++) {
                    char original = cur[i];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == original) continue;
                        cur[i] = c;
                        String next = new String(cur);

                        if (next.equals(endWord)) return length + 1;
                        if (words.remove(next)) q.offer(next);
                    }
                    cur[i] = original;
                }
            }
            length++;
        }
        return 0;
    }
}
