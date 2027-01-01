class Solution {
    public int[] getConcatenation(int[] nums) {
        int x = nums.length;
        int[] answer = new int[x * 2]; 

        for(int i = 0; i < x; i++) {
            answer[i] = nums[i];
            answer[x + i] = nums[i];
        }

        return answer;
    }
}