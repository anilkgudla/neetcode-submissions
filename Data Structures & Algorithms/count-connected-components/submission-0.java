class Solution {
    public int countComponents(int n, int[][] edges) {
        int result = n;
        int[] parent = new int[n];
        int[] size = new int[n];
        for(int i=0;i<n;i++){
            parent[i] = i;
            size[i] = 1;
        }
        for(int[] edge:edges){
            if(union(edge[0], edge[1], parent, size)){
                result--;
            }
        }
        return result;
    }

    int find(int n, int[] parent){
        if(n==parent[n]){
            return n;
        }
        return parent[n] = find(parent[n], parent);
    }

    boolean union(int a, int b, int[] parent, int[] size){
        int aparent = find(a, parent);
        int bparent = find(b, parent);

        if(aparent == bparent){
            return false;
        }
        if(size[aparent] < size[bparent]){
            parent[aparent] = bparent;
            size[bparent] += size[aparent];
        } else {
            parent[bparent] = aparent;
            size[aparent] += size[bparent];
        }
        return true;
    }
}
