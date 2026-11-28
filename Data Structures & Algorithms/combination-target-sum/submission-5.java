class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<Integer> currentList = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();
        backtracking(nums,currentList,result,target,0);
        return result;
    }

    void backtracking(int[] nums, List<Integer> currentList, List<List<Integer>> result, int target, int index){
        if(target == 0){
            result.add(new ArrayList<>(currentList));
            return;
        }
        for(int i=index;i<nums.length;i++){
            if(target<nums[i]){
                return;
            }
            currentList.add(nums[i]);
            backtracking(nums,currentList,result,target-nums[i],i);
            currentList.remove(currentList.size()-1);
        }
    }

}