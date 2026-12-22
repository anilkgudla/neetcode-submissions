class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int[] parent = new int[edges.length+1];
        for(int i=1;i<=edges.length;i++){
            parent[i] = i;
        }

        for(int[] edge:edges){
            if(!union(edge[0], edge[1], parent)){
                return edge;
            }
        }
        return new int[0];
    }

    int find(int x, int[] parent){
        if(x == parent[x]){
            return x;
        }
        return parent[x] = find(parent[x], parent);
    }

    boolean union(int a, int b, int[] parent){
        int aroot = find(a, parent);
        int broot = find(b, parent);
        if(aroot != broot){
            parent[broot] = aroot;
            return true;
        }
        return false;
    }
}
