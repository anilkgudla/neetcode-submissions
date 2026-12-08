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
        intervals.sort((a,b)-> Integer.compare(a.start, b.start));
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int rooms = 0;
        for(Interval interval:intervals){
            if(!pq.isEmpty() && pq.peek() <= interval.start){
                pq.poll();
            } else {
                rooms++;
            }
            pq.offer(interval.end);
        }
        return rooms;
    }
}
