class Solution {
    static int getIndex(Character c) {
        if(c >= 'A' && c <= 'Z') {
            return c - 'A';
        }

        return 0;
    }

    static int getMostFrequentCharCount(int[] arr) {
        int maxCount = 0;

        for(int i = 0; i < arr.length; i++) {
            maxCount = Math.max(maxCount, arr[i]);
        }

        return maxCount;
    }

    public int characterReplacement(String s, int k) {
        // for replacement we should minimize replacements
        // we should replace the least frequent character in the string
        int maxLen = 0;
        int[] charArray = new int[26];
        int left = 0;

        for(int right = 0; right < s.length(); right++) {
            Character c = s.charAt(right);

            // add the character to an array of 26 
            int charIndex = getIndex(c);
            charArray[charIndex]++;

            // get most frequent character
            int mostFreq = getMostFrequentCharCount(charArray);
            int windowSize = right - left + 1;
            int remaining = windowSize - mostFreq;

            if(remaining > k) {
                int leftIndex = getIndex(s.charAt(left));
                charArray[leftIndex]--;
                left++;
            }

            maxLen = Math.max(maxLen, (right - left + 1));
        }

        return maxLen;
    }
}
