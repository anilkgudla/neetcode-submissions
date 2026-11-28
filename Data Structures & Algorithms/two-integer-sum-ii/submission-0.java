class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int j = numbers.length-1;
        int i = 0;
        while(i<j){
            int sum = numbers[i] + numbers[j];
            if(sum == target){
                return new int[]{i+1, j+1};
            } else if (sum < target){
                i++;
            } else {
                j--;
            }
        }
        return new int[]{};
    }

    /*public int[] twoSum(int[] numbers, int target) {
        Map<Integer, Integer> m = new HashMap<>();
        for(int i=0;i<numbers.length;i++){
            int comp = target - numbers[i];
            if(m.containsKey(comp)){
                return new int[]{m.get(comp), i+1};
            } 
            m.put(numbers[i], i+1);
        }
        return new int[]{};
    }*/
}
