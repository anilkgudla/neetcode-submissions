class Solution {

    public String encode(List<String> strs) {
        StringBuilder s = new StringBuilder();
        for(String s1:strs){
            s.append(s1.length()).append("#").append(s1);
        }
        return s.toString();
    }

    public List<String> decode(String str) {
        int i = 0;
        int j = 0;
        List<String> a = new ArrayList<>();
        while(i<str.length()){
            while(str.charAt(j) != '#'){
                j++;
            }
            int length = Integer.parseInt(str.substring(i, j));
            String s = str.substring(j+1, j+1+length);
            a.add(s);
            i = j+1+length;
            j = i;
        }
        return a;
    }
}
