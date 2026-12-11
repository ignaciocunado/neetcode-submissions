class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int n = intervals.length;
        int[][] res = new int[n + 1][];

        int i = 0;
        while (i < n && intervals[i][0] < newInterval[0]) {
            res[i] = intervals[i];
            i++;
        }
        res[i] = newInterval;
        while (i < n) {
            res[i + 1] = intervals[i];
            i++;
        }
        return merge(res);
    }

    private int[][] merge(int[][] intervals) {
        List<int[]> res = new ArrayList<>();

        for (int[] cur : intervals) {
            if (res.isEmpty() || res.get(res.size() - 1)[1] < cur[0]) {
                res.add(cur);
            } else {
                int[] last = res.get(res.size() - 1);
                last[1] = Math.max(last[1], cur[1]);
            }
        }
        return res.toArray(new int[0][]);
    }
}
