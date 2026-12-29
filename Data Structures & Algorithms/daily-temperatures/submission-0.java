class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Deque<Integer> stack = new ArrayDeque<>();
        int length = temperatures.length;
        int[] result = new int[length];
        for(int i=0;i<length;i++){
            while(!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]){
                int curr = stack.pop();
                result[curr] = i-curr;
            }
            stack.push(i);
        }
        return result;
    }
}
