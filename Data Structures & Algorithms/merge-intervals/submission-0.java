class Solution {
    public int[][] merge(int[][] intervals) {
        int i =0;
        int j =0;

        List<int[]> result = new ArrayList<>();
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));
        
        while(i<intervals.length){
            j = i+1;
            while(j<intervals.length && intervals[j][0]<=intervals[i][1]){
                intervals[i][1] = Math.max(intervals[i][1], intervals[j][1]);
                j++;
            }
            result.add(intervals[i]);
            i=j;
        }

        return result.toArray(new int[result.size()][]);
    }
}
