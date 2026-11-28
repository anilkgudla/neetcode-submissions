class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<Integer> currentList = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();
        backtracking(candidates, 0, currentList, result, 0, target);
        return result;
    }

    void backtracking(int[] candidates, int index, List<Integer> currentList, List<List<Integer>> result, int sum, int target){
        if(sum == target){
            result.add(new ArrayList<>(currentList));
            return;
        }
        for(int i = index;i<candidates.length; i++){
            if(i>index && candidates[i] == candidates[i-1]) {
                continue;
            }
            if(target >= sum){
                sum += candidates[i];
                currentList.add(candidates[i]);
                backtracking(candidates, i+1, currentList, result, sum, target);
                currentList.remove(currentList.size() -1);
                sum -= candidates[i];
            } else {
                break;
            }
        }
    }
}
