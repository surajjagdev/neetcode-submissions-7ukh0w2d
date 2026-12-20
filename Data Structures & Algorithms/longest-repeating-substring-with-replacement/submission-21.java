class Solution {
    int mostFrequent(int[]arr) {
        int count = 0;
        
        for(int i = 0; i < arr.length; i++) {
            count = Math.max(count, arr[i]);
        }

        return count;
    }

    int getKey(char c) {
        return c - 'A';
    }

    public int characterReplacement(String s, int k) {
        // we should ideally keep the most frequent characters
        // we can move a window and in the window we can we how many chars
        // we need to replace. If len - mostfreq > k -> then we shift the left ptr
        int left = 0;
        int maxLen = 0;
        int[] charArray = new int[26];

        for(int right = 0; right < s.length(); right++) {

            // add current character to array
            int key = getKey(s.charAt(right));
            charArray[key]++;

            // get most frequent character and current length of the window
            int currLen = right - left + 1;
            int mostFreq = mostFrequent(charArray);
            int remaining = currLen - mostFreq;

            if(remaining > k) {
                int leftIndex = getKey(s.charAt(left));
                charArray[leftIndex]--;
                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }
        

        return maxLen;
    }
}
