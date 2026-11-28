class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        //Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> currentList = new ArrayList<>();
        backtracking(nums, 0, target, result, currentList);
        return result;
    }

    void backtracking(int[] nums, int startIndex, int target, List<List<Integer>> result, List<Integer> currentList) {
        if(target == 0){
            result.add(new ArrayList<>(currentList));
            return;
        }
        for(int i=startIndex; i<nums.length; i++){
            if (nums[i] > target) {
                continue;
            }
            currentList.add(nums[i]);
            backtracking(nums, i, target-nums[i], result, currentList);
            currentList.remove(currentList.size() - 1);
        }
    }
}
