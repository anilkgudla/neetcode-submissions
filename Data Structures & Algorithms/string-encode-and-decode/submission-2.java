class Solution {

    public String encode(List<String> strs) {
        StringBuilder s = new StringBuilder();
        for(String str: strs){
            s.append(str.length()).append('#').append(str);
        }
        return s.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        int len = str.length();
        int i =0;
        int j=0;
        while(i<len){
            while(str.charAt(j) != '#'){
                j++;
            }
            int length = Integer.parseInt(str.substring(i,j));
            result.add(str.substring(j+1,j+1+length));
            i=j+1+length;
            j=i;
        }
        return result;
    }
}
