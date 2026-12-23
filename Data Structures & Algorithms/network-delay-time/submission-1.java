class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        int result = 0;
        int[] distancearray = new int[n+1];
        //set initial distance from root to all other nodes
        Arrays.fill(distancearray, Integer.MAX_VALUE);
        distancearray[k] = 0;
        PriorityQueue<int[]> q = new PriorityQueue<>(
            (a,b) -> Integer.compare(a[1], b[1])
        );

        //convert the times to graph
        List<int[]>[] graph = new ArrayList[n+1];
        for(int i=1;i<=n;i++){
            graph[i] = new ArrayList<>();
        }
        for(int[] time:times){
            graph[time[0]].add(new int[]{time[1], time[2]});
        }
        //add given start element to queue
        q.offer(new int[]{k, 0});
        while(!q.isEmpty()){
            int[] element = q.poll();
            int connectednode = element[0];
            int distance = element[1];
            //check with current distance
            if(distance > distancearray[connectednode]){
                continue;
            }
            for(int[] node:graph[connectednode]){
                int total = distance + node[1];
                if(distancearray[node[0]]>total){
                    distancearray[node[0]] = total;
                    q.offer(new int[]{node[0], total});
                }
            }
        }
        //find the max from the array if not Infinity value
        for(int i=1;i<=n;i++){
            if(distancearray[i] == Integer.MAX_VALUE){
                return -1;
            }
            result = Math.max(result, distancearray[i]);
        }
        return result;
    }
}
