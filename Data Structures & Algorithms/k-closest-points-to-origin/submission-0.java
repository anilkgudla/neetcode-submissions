class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b) -> Long.compare(distance(b), distance(a))
        );

        for(int[] point:points){
            pq.offer(point);
            if(pq.size()>k){
                pq.poll();
            }
        }

        int[][] result = new int[k][2];
        for(int i =0;i<k;i++){
            result[i] = pq.poll();
        }
        return result;
    }

    long distance(int[] point){
        return (long)point[0] * point[0] + (long)point[1] * point[1];
    }
}