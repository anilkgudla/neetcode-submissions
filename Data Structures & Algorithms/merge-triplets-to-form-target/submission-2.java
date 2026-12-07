class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        int maxA = 0;
        int maxB = 0;
        int maxC = 0;
        for(int[] triplet: triplets){
            if((target[0] < triplet[0]) || (target[1] < triplet[1]) || (target[2] < triplet[2])){
                continue;
            }
            maxA = Math.max(maxA, triplet[0]);
            maxB = Math.max(maxB, triplet[1]);
            maxC = Math.max(maxC, triplet[2]);
        }
        if((maxA == target[0]) && (maxB == target[1]) && (maxC == target[2])){
            return true;
        }
        return false;
    }
}
