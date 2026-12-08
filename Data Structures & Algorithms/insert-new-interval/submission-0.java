class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        boolean newAdded = false;
        
        List<int[]> resultarray = new ArrayList<>();
        for(int i =0;i<intervals.length; i++){
            if(newAdded){
                resultarray.add(intervals[i]);
            } else if(intervals[i][1] < newInterval[0]){
                resultarray.add(intervals[i]);
            } else if(intervals[i][0] > newInterval[1]){
                resultarray.add(newInterval);
                resultarray.add(intervals[i]);
                newAdded = true;
            } else {
                newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
                newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            }
        }
        if(!newAdded){
            resultarray.add(newInterval);
        }
        return resultarray.toArray(new int[resultarray.size()][]);
    }
}
