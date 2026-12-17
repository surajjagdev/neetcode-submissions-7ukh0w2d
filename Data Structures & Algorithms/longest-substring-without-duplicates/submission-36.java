class Solution {
    public int lengthOfLongestSubstring(String s) {
        // we keep a hashmap for chars
        HashMap<Character, Integer> mp = new HashMap<>();
        int left = 0;
        int maxLen = 0;

        for(int right = 0; right < s.length(); right++) {
            // check to see if the char is already in the map
            char b = s.charAt(right);
            while(mp.get(b) != null) {
                mp.remove(s.charAt(left++));
            }

            mp.put(b, right);

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}
