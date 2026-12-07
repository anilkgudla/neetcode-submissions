class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totalcost = 0;
        int currentcost = 0;
        int start = 0;
        for(int i =0;i<gas.length;i++){
            int diff = gas[i] - cost[i];
            totalcost += diff;
            currentcost += diff;
            if(currentcost < 0){
                currentcost = 0;
                start = i+1;
            }
        }
        if(totalcost < 0){
            return -1;
        }
        return start;
    }
}
