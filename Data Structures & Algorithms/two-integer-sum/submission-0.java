class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> positionMap = new HashMap<Integer, Integer>();
        for(int i=0; i<nums.length; i++){
            int complimentory = target - nums[i];
            if(positionMap.containsKey(complimentory)) {
                return new int[]{positionMap.get(complimentory), i};
            }
            positionMap.put(nums[i], i);
        }
        return new int[]{0,0};
    }
}
