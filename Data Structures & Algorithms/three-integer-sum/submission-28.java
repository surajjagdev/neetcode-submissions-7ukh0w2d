class Solution {
    private void kSum(int[]nums, int start, int k, int target, List<Integer> path, List<List<Integer>> res) {
        int N = nums.length;

        if(k == 2) {
            // 2 sum
            int left = start;
            int right = N - 1;

            while(left < right) {
                int currSum = nums[left] + nums[right];

                if(currSum == target) {
                    ArrayList<Integer> cp = new ArrayList<>(path);
                    cp.add(nums[left]);
                    cp.add(nums[right]);
                    res.add(cp);

                    // found one solution, can be more, skip all duplicates
                    left++;
                    right--;

                    while(left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }
                } else if(currSum < target) {
                    left++;
                } else{
                    right--;
                }
            }
        } else {
            for(int i = start; i < N - k + 1; i++) {
                // skip all duplicates
                if(i > start&& nums[i] == nums[i - 1]) {
                    continue;
                }

                // add current number to the path and backtrack
                path.add(nums[i]);
                kSum(nums, i + 1, k - 1, target - nums[i], path, res);
                
                // pop from path
                path.remove(path.size() - 1);
            }
        }
    }

    public List<List<Integer>> threeSum(int[] nums) {
        // we cannot have duplicates, so we should sort the array
        Arrays.sort(nums);

        int k = 3;
        int target = 0;
        int start = 0;
        List<List<Integer>> res = new ArrayList<>();

        kSum(nums, start, k, target, new ArrayList<>(), res);

        return res;
    }
}
