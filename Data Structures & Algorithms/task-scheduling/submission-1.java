class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] taskarray = new int[26];
        for(char task:tasks){
            taskarray[task-'A']++;
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int task:taskarray){
            if(task != 0){
                pq.offer(task);
            }
        }

        int cycle = 0;
        Queue<int[]> tempqueue = new ArrayDeque<>();
        while(!tempqueue.isEmpty() || !pq.isEmpty()){
            while(!tempqueue.isEmpty() && tempqueue.peek()[1]<= cycle){
                pq.offer(tempqueue.poll()[0]);
            }
            if(!pq.isEmpty()){
                int remaining = pq.poll()-1;
                if(remaining>0){
                    tempqueue.offer(new int[]{remaining, cycle+n+1});
                }
            }
            cycle++;  
        }
        return cycle;
    }
}
