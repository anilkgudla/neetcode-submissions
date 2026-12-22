class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        //Create the dependency list based on grid
        List<List<Integer>> dependencies = new ArrayList<>();

        for(int i=0;i<numCourses;i++){
            dependencies.add(new ArrayList<>());
        }
        for(int[] p:prerequisites){
            dependencies.get(p[0]).add(p[1]);
        }

        //iterate each course which is not processed already through dfs
        int[] state = new int[numCourses];
        for(int i=0;i<numCourses;i++){
            if(state[i] == 0){
                if(!dfs(dependencies, state, i)){
                    return false;
                }
            }
        }

        return true;
    }

    boolean dfs(List<List<Integer>> dependencies, int[] state, int i){
        if(state[i] == 1){
            return false;
        }
        if(state[i] == 2){
            return true;
        }
        state[i] = 1;
        for(int n:dependencies.get(i)){
            if(!dfs(dependencies, state, n)){
                return false;
            }
        }
        state[i] = 2;
        return true;
    }
}
