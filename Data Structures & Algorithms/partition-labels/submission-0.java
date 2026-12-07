class Solution {
    public List<Integer> partitionLabels(String s) {
        List<Integer> result = new ArrayList<>();
        int[] nums = new int[26];
        for(int i=0;i<s.length();i++){
            nums[s.charAt(i) - 'a'] = i;
        }

        int size = 0;
        int max = 0;
        for(int i =0;i<s.length();i++){
            int index = s.charAt(i) - 'a';
            max = Math.max(max, nums[index]);
            size++;
            if(i==max){
                result.add(size);
                size = 0;
            }
        }

        return result;

    }
}
