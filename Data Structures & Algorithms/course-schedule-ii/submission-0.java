class Solution {
    int k = 0;
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> dependencies = new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            dependencies.add(new ArrayList<>());
        }
        for(int[] p:prerequisites){
            dependencies.get(p[0]).add(p[1]);
        }
        int[] state = new int[numCourses];
        int[] result = new int[numCourses];

        for(int i=0;i<numCourses;i++){
            if(state[i]==0){
                if(!dfs(dependencies, state, i, result)){
                    return new int[0];
                }
            }
        }
        return result;
    }

    boolean dfs(List<List<Integer>> dependencies, int[] state, int i, int[] result){
        if(state[i] == 1){
            return false;
        }
        if(state[i] == 2){
            return true;
        }
        state[i] = 1;
        for(int d:dependencies.get(i)){
            if(!dfs(dependencies, state, d, result)){
                return false;
            }
        }
        state[i] = 2;
        result[k++] = i;
        
        return true;
    }
}
