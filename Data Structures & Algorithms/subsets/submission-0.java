class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> currentList = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();
        backtracking(nums, 0, currentList, result);
        return result;
    }

    void backtracking(int[] nums, int startIndex, List<Integer> currentList, List<List<Integer>> result) {
        result.add(new ArrayList<>(currentList));
        for(int i=startIndex;i<nums.length;i++){
            currentList.add(nums[i]);
            backtracking(nums, i+1, currentList, result);
            currentList.remove(currentList.size()-1);
        }
    }
}
