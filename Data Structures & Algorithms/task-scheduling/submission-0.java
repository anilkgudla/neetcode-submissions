class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] chararray = new int[26];
        for(char task:tasks){
            chararray[task - 'A']++;
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int c:chararray){
            if(c != 0){
                pq.offer(c);
            }
        }

        Queue<int[]> tempqueue = new ArrayDeque<>();
        int num = 0;
        while(!pq.isEmpty() || !tempqueue.isEmpty()){
            while(!tempqueue.isEmpty()){
                int[] elem = tempqueue.peek();
                if(elem[1] <= num){
                    pq.offer(tempqueue.poll()[0]);
                } else {
                    break;
                }
            }

            if(!pq.isEmpty()){
                int e = pq.poll()-1;
                if(e > 0){
                    tempqueue.offer(new int[]{e, num+n+1});
                }
            }
            num++;
        }
        return num;
    }
}
