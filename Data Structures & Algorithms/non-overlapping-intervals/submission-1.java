class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a,b)-> Integer.compare(a[0], b[0]));

        int i = 0;
        int j = 0;
        List<int[]> eraselist = new ArrayList<>();
        int result = 0;
        while(i<intervals.length){
            j = i+1;
            while(j<intervals.length && intervals[j][0]<intervals[i][1]){
                result++;
                if(intervals[i][1] > intervals[j][1]){
                    i=j;
                }
                j++;
            }
            i=j;
        }
        return result;
    }
}
