class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        //Fix a number, find the compliment of the fixed number among the remaining using the 2 sum
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();

        for(int i=0;i<nums.length;i++){
            if(i>0 && nums[i] == nums[i-1]){
                continue;
            }
            int target = nums[i] * -1;
            int j = i+1;
            int k = nums.length-1;
            while(j<k){
                int sum = nums[j] + nums[k];
                if(sum == target){
                    result.add(new ArrayList<>(Arrays.asList(nums[i],nums[j],nums[k])));
                    j++;
                    k--;
                    while(j<k && nums[j]==nums[j-1]){
                        j++;
                    }
                    while(j<k && nums[k]==nums[k+1]){
                        k--;
                    }
                } else if(sum<target) {
                    j++;
                } else {
                    k--;
                }
            }
        }
        return result;
    }
}
