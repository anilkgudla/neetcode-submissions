class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int i = 1;
        int j = -1;

        for(int pile:piles){
            j = Math.max(j,pile);
        }

        while(i<=j){
            int mid = i + (j-i)/2;
            long num = 0;
            for(int pile:piles){
                if(pile%mid == 0){
                    num += pile/mid;
                } else {
                    num += (pile/mid) + 1;
                }
                
            }
            if(num<=h){
                j=mid-1;
            } else {
                i = mid+1;
            }
        }

        return i;
    }
}
