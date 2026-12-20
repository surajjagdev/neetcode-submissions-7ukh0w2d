class Solution {
    int getKey(char c) {
        // if it upper case or lower case ?
        if(c >= 'a' && c <= 'z') {
            return c - 'a';
        }

        return (c - 'A') + 26;
    }

    boolean matchArr(int[] arr1, int[] arr2) {
        for(int i = 0; i < arr2.length; i++) {
            if(arr2[i] < arr1[i]) {
                return false;
            }
        }

        return true;
    }

    public String minWindow(String s, String t) {
        // we need the minimum window size, so we should
        // build a char array of t first
        // we can set first 26 indexes to be for lower case, and rest for upper case
    
        int V = 26 * 2;
        int[] tArr = new int[V];
        int[] sArr = new int[V];
        int startIndex = -1;
        int maxLen = Integer.MAX_VALUE;

        for(int i = 0; i < t.length(); i++) {
            int key = getKey(t.charAt(i));
            tArr[key]++;
        }

        int left = 0;

        // loop every character for string s
        for(int right = 0; right < s.length(); right++) {
            int rightKey = getKey(s.charAt(right));

            // lets increment 
            sArr[rightKey]++;

            // we keep adding till sArr has a substring of t
            // so has atleast t's chars and duplicates, 
            while(matchArr(tArr, sArr)) {
                int currLen = right - left + 1;

                if(currLen < maxLen) {
                    startIndex = left;
                    maxLen = currLen;
                }

                // move the left index and decrement its count and see if window is still 
                // valid?
                int leftIndex = getKey(s.charAt(left));
                sArr[leftIndex]--;
                left++;
            }
        }

        return startIndex == -1 ? "": s.substring(startIndex, startIndex + maxLen);
    }
}
