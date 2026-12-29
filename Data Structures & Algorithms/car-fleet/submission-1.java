class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int size = position.length;
        int[][] cars = new int[size][2];
        for(int i=0;i<size;i++){
            cars[i][0] = position[i];
            cars[i][1] = speed[i];
        }
        Arrays.sort(cars, (a,b) -> Integer.compare(a[0], b[0]));
        double maxtime = 0;
        int result = 0;
        for(int i=size-1;i>=0;i--){
            double time = (double)(target - cars[i][0])/cars[i][1];
            if(time>maxtime){
                maxtime = time;
                result++;
            }
        }
        return result;
    }
}
