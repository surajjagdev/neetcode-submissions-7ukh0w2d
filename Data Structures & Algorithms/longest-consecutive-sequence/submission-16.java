class Solution {
    public int longestConsecutive(int[] nums) {
        // we can place everything in a hashse†
        HashSet<Integer> mp = new HashSet<>();

        for(int num: nums) {
            if(!mp.contains(num)) {
                mp.add(num);
            }
        }

        int maxLen = 0;

        // go through every number in the array
        // see if we have the number right below it
        // if it does not exist, current number is start of the sequence
        for(int i = 0; i < nums.length; i++) {
            int num = nums[i];
            int prevNum = num - 1;

            if(mp.contains(prevNum)) {
                continue;
            }

            int j = 1;

            while(mp.contains(num + j)) {
                j++;
            }

            maxLen = Math.max(maxLen, j);
        }


        return maxLen;
    }
}
