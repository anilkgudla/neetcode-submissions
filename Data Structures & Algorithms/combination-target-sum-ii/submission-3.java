class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<Integer> currentList = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();
        backtracking(candidates, target, currentList, result,0);
        return result;
    }

    void backtracking(int[] candidates, int target, List<Integer> currentList, List<List<Integer>> result, int index){
        if(target == 0){
            result.add(new ArrayList<>(currentList));
            return;
        }
        for(int i=index;i<candidates.length;i++){
            if(i>index && candidates[i] == candidates[i-1]){
                continue;
            }
            if(target<candidates[i]){
                break;
            }
            currentList.add(candidates[i]);
            backtracking(candidates, target-candidates[i], currentList, result,i+1);
            currentList.remove(currentList.size()-1);
        }
    }
}
