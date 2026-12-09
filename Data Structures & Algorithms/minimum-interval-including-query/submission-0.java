class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        int[] result = new int[queries.length];

        Arrays.sort(intervals, (a,b)-> Integer.compare(a[0], b[0]));
        
        int[][] sortedqueries = new int[queries.length][2];
        for(int i =0;i<queries.length;i++){
            sortedqueries[i][0] = queries[i];
            sortedqueries[i][1] = i;
        }
        Arrays.sort(sortedqueries, (a,b)-> Integer.compare(a[0], b[0]));
        
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(a[1]-a[0]+1, b[1]-b[0]+1)
        );

        int j =0;
        for(int i=0;i<sortedqueries.length;i++){
            int currentquery = sortedqueries[i][0];
            while(j<intervals.length && intervals[j][0]<=currentquery){
                pq.offer(intervals[j]);
                j++;
            }
            while(!pq.isEmpty() && pq.peek()[1]<currentquery){
                pq.poll();
            }
            
            int index = sortedqueries[i][1];
            if(pq.isEmpty()){
                result[index] = -1;
            } else {
                result[index] = pq.peek()[1] - pq.peek()[0] + 1;
            }
        }

        return result;
    }
}
