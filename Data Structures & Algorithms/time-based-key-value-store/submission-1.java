class TimeMap {
    Map<String, List<Pair<Integer, String>>> m;

    public TimeMap() {
        m = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        m.putIfAbsent(key, new ArrayList<>());
        m.get(key).add(new Pair<>(timestamp, value));
    }
    
    public String get(String key, int timestamp) {
        if(!m.containsKey(key)){
            return "";
        }
        List<Pair<Integer, String>> pairs = m.get(key);
        int i =0;
        int j = pairs.size()-1;
        int result=-1;
        while(i<=j){
            int mid = (i+j)/2;
            if(pairs.get(mid).getKey() == timestamp) {
                return pairs.get(mid).getValue();
            } else if(pairs.get(mid).getKey() < timestamp){
                result = mid;
                i=mid+1;
            } else {
                j=mid-1;
            }
        }
        return result == -1 ? "" : pairs.get(result).getValue();
    }
}
