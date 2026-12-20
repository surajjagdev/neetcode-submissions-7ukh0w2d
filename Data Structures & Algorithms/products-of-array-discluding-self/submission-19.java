class Solution {
    public int[] productExceptSelf(int[] nums) {
        // have a prefix array
        // have a suffix array
        int N = nums.length;
        int[] prefix = new int[N];
        int[] suffix = new int[N];

        // prefix means everything before this index. 
        for(int i = 0; i < N; i++) {
            if(i == 0) {
                prefix[i] = 1;
            } else {
                prefix[i] = nums[i-1] * prefix[i - 1];
            }
        }

        for(int i = N - 1; i >= 0; i--) {
            if(i == suffix.length - 1) {
                suffix[i] = 1;
            } else {
                suffix[i] = nums[i+1] * suffix[i + 1];
            }
        }

        for(int i = 0; i < N; i++) {
            prefix[i] = prefix[i] * suffix[i];
        }

        return prefix;
    }
}  
