class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if(hand.length % groupSize != 0){
            return false;
        }
        Arrays.sort(hand);
        Map<Integer, Integer> m = new HashMap<>();
        for(int h:hand){
            m.put(h, m.getOrDefault(h, 0)+1);
        }
        for(int h:hand){
            if(m.get(h) == 0){
                continue;
            }
            for(int i=0;i<groupSize;i++){
                int nextElement = h+i;
                if(!m.containsKey(nextElement) || m.get(nextElement) == 0){
                    return false;
                }
                m.put(nextElement, m.get(nextElement)-1);
            }
        }
        return true;
    }
}
