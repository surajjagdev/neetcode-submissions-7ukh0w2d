class Solution {
    public int lengthOfLongestSubstring(String s) {
        // we keep adding chars to a mp, 
        // we keep a left and right pointer.
        // when we see a character we have previously, we increment
        // the pointer to seen + 1, only iff it is bigger than our current
        // left pointer
        int left = 0;
        int maxLen = 0;
        HashMap<Character, Integer> mp = new HashMap<>();

        for(int right = 0; right < s.length(); right++) {
            if(mp.get(s.charAt(right)) != null && mp.get(s.charAt(right)) + 1 > left) {
                left = mp.get(s.charAt(right)) + 1;
            }

            mp.put(s.charAt(right), right);

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}
