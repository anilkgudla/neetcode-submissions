class Solution {
    public List<String> letterCombinations(String digits) {
        Map<Character,List<Character>> m = new HashMap<>();
        m.put('2', Arrays.asList('a', 'b', 'c'));
        m.put('3', Arrays.asList('d', 'e', 'f'));
        m.put('4', Arrays.asList('g', 'h', 'i'));
        m.put('5', Arrays.asList('j', 'k', 'l'));
        m.put('6', Arrays.asList('m', 'n', 'o'));
        m.put('7', Arrays.asList('p', 'q', 'r', 's'));
        m.put('8', Arrays.asList('t', 'u', 'v'));
        m.put('9', Arrays.asList('w', 'x', 'y', 'z'));
        List<String> result = new ArrayList<>();
        if(digits.length() == 0){
            return result;
        }
        StringBuilder s = new StringBuilder();
        backtracking(digits, m, s, result, 0);
        return result;
    }

    void backtracking(String digits, Map<Character,List<Character>> m, StringBuilder s, List<String> result, int index){
        if(s.length() == digits.length()){
            result.add(s.toString());
            return;
        }
        Character c1 = digits.charAt(index);
        List<Character> currentChar = m.get(c1);
        for(Character c:currentChar){
            s.append(c);
            backtracking(digits, m, s, result, index+1);
            s.deleteCharAt(s.length()-1);
        }
    }
}
