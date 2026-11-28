class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<Integer> currentList = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();
        backtracking(candidates, target, 0, 0, currentList, result);
        return result;
    }

    void backtracking(int[] candidates, int target, int sum, int index, List<Integer> currentList, List<List<Integer>> result){
        if(sum == target){
            result.add(new ArrayList<>(currentList));
            return;
        }
        for(int i = index; i<candidates.length; i++){
            if(i>index && candidates[i] == candidates[i-1]){
                continue;
            }
            if(target >= sum){
                currentList.add(candidates[i]);
                sum = sum + candidates[i];
                backtracking(candidates, target, sum, i+1, currentList, result);
                currentList.remove(currentList.size()-1);
                sum = sum-candidates[i];
            } else {
                break;
            }
        }
    }
}
