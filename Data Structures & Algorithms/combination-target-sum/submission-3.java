class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<Integer> currentList = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();
        backtracking(nums, target, 0, currentList, result);
        return result;
    }

    void backtracking(int[] nums, int target, int index, List<Integer> currentList, List<List<Integer>> result) {
        if(target == 0){
            result.add(new ArrayList<>(currentList));
            return;
        }
        for(int i=index; i<nums.length; i++) {
            if(target < nums[i]){
                break;
            }
            currentList.add(nums[i]);
            backtracking(nums, target-nums[i], i, currentList, result);
            currentList.remove(currentList.size()-1);
        }
    }

}