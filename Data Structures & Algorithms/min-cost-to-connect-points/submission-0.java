class Solution {
    public int minCostConnectPoints(int[][] points) {
        int result = 0;
        int length = points.length;
        int edgescovered = 0;
        //prepare all edges
        List<int[]> edges = new ArrayList<>();
        for(int i=0;i<length;i++){
            for(int j=i+1;j<length;j++){
                int distance = Math.abs(points[i][0]-points[j][0])+Math.abs(points[i][1]-points[j][1]);
                edges.add(new int[]{i, j, distance});
            }
        }
        //sort edges
        edges.sort((a,b) -> Integer.compare(a[2], b[2]));
        //process each edge
        int[] parent = new int[length];
        int[] size = new int[length];

        for(int k=0;k<length;k++){
            parent[k] = k;
            size[k] = 1;
        }

        for(int[] edge:edges){
            if(!union(edge[0], edge[1], parent, size) && (edgescovered < length)){
                edgescovered++;
                result += edge[2];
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

    boolean union(int x, int y, int[] parent, int[] size){
        int px = find(x, parent);
        int py = find(y, parent);
        if(px == py){
            return true;
        }
        if(size[px] < size[py]){
            parent[px] = py;
            size[py] += size[px];
        } else {
            parent[py] = px;
            size[px] += size[py];
        }
        return false;
    }
}
