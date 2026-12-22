class Solution {
    public boolean validTree(int n, int[][] edges) {
        
        if(edges.length != n-1){
            return false;
        }
        
        List<List<Integer>> dependencies = new ArrayList<>();
        for(int i=0;i<n;i++){
            dependencies.add(new ArrayList<>());
        }
        for(int[] edge:edges){
            dependencies.get(edge[0]).add(edge[1]);
            dependencies.get(edge[1]).add(edge[0]);
        }
        boolean[] visited = new boolean[n];
        visited[0] = true;
        isconnected(dependencies, visited, 0);
        for(boolean v:visited){
            if(!v){
                return false;
            }
        }
        return true;
    }

    void isconnected(List<List<Integer>> dependencies, boolean[] visited, int index){
        for(int d:dependencies.get(index)){
            if(!visited[d]){
                visited[d] = true;
                isconnected(dependencies, visited, d);
            }
        }
    }
}
