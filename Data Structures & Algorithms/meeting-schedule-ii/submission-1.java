/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        Collections.sort(intervals, (i1, i2) -> i1.start - i2.start);
        PriorityQueue<Interval> pq = new PriorityQueue<>((i1, i2) -> i1.end - i2.end);

        for(Interval i : intervals) {
            if(! pq.isEmpty() && pq.peek().end <= i.start) {
                pq.poll();
            }
            pq.add(i);
        }
        
        return pq.size();
    }
}
