class CountSquares {

    Map<String, Integer> m;

    public CountSquares() {
        m = new HashMap<>();
    }
    
    public void add(int[] point) {
        String str = point[0] + "," + point[1];
        m.put(str, m.getOrDefault(str, 0)+1);
    }
    
    public int count(int[] point) {
        String pointStr = point[0] + "," + point[1];
        int total = 0;
        int x = point[0];
        int y = point[1];

        for(String p:m.keySet()){
            String[] str = p.split(",");
            int x1 = Integer.parseInt(str[0]);
            int y1 = Integer.parseInt(str[1]);

            if((x!=x1) || (y == y1)){
                continue;
            }

            int d = Math.abs(y-y1);

            String pointALeft = (x-d) + "," + y;
            String pointBLeft = (x-d) + "," + y1;
            String pointARight = (x+d) + "," + y;
            String pointBRight = (x+d) + "," + y1;

            total += m.get(p) * m.getOrDefault(pointALeft, 0) * m.getOrDefault(pointBLeft, 0);
            total += m.get(p) * m.getOrDefault(pointARight, 0) * m.getOrDefault(pointBRight, 0);
        }
        return total;
    }
}
