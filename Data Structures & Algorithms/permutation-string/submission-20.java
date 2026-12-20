class Solution {
    int getKey(char c) {
        return c - 'a';
    }

    boolean equalArrays(int[] arr1, int[] arr2) {
        for(int i = 0; i < arr1.length; i++) {
            if(arr2[i] < arr1[i]) {
                return false;
            }
        }

        return true;
    }

    public boolean checkInclusion(String s1, String s2) {
        // we can create a char arrray for s1
        int[] s1arr = new int[26];
        int[] s2arr = new int[26];

        for(int i = 0; i < s1.length(); i++) {
            int key = getKey(s1.charAt(i));
            s1arr[key]++;
        }

        int left = 0;

        // permutation means that we can have characters in any order, 
        // but we should just look at a window the size of s1

        for(int right = 0; right < s2.length(); right++) {
            int key = getKey(s2.charAt(right));
            // add to s2 array
            s2arr[key]++;

            // are we outside the window, if so decrease the window size
            if((right - left + 1) > s1.length()) {
                int leftKey = getKey(s2.charAt(left));
                s2arr[leftKey]--;
                left++;
            }


            // do the 2 arrays match?
            if(equalArrays(s1arr, s2arr)) {
                return true;
            }
        }

        return false;
    }
}
