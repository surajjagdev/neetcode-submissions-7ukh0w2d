class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] res = new int[nums.length * 2];

        for(int i = 0; i < nums.length; i++) {
            int num = nums[i];
            res[i] = num;
            res[i + nums.length] = num;
        }

        return res;
    }
}