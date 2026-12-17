class Solution {
    public int lengthOfLongestSubstring(String s) {
        // we keep a hashmap for chars
        HashMap<Character, Integer> mp = new HashMap<>();
        int left = 0;
        int maxLen = 0;

        for(int right = 0; right < s.length(); right++) {
            // check to see if the char is already in the map
            char b = s.charAt(right);
            Integer lastIndex = mp.get(b);
            if(lastIndex != null && lastIndex + 1 > left) {
                // that means we have already see the current 
                // char, so we can inc left = lastIndex + 1
                left = lastIndex + 1;
            }
            mp.put(b, right);

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}
