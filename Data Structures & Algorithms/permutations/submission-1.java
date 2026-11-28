class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<Integer> currentList = new ArrayList<>();
        Set<Integer> visited = new HashSet<Integer>();
        List<List<Integer>> result = new ArrayList<>();
        backtracking(nums, currentList, visited, result);
        return result;
    }

    void backtracking(int[] nums, List<Integer> currentList, Set<Integer> visited, List<List<Integer>> result) {
        if(currentList.size() == nums.length){
            result.add(new ArrayList<>(currentList));
            return;
        }
        for(int i =0;i<nums.length;i++){
            if(!visited.contains(nums[i])){
                currentList.add(nums[i]);
                visited.add(nums[i]);
                backtracking(nums, currentList, visited, result);
                currentList.remove(currentList.size()-1);
                visited.remove(nums[i]);
            }
        }
    }
}
