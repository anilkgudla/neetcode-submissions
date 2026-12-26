class Solution {
    public int reverseBits(int n) {
        int result = 0;
        for(int i=0;i<32;i++){
            result <<= 1; //Shifts left one digit, giving room to add at end of result
            result |= (n & 1); //Extracts the last digit from n and add it to the end of result
            n >>>= 1; //Shifts right to move to the next character within input
        }
        return result;
    }
}
