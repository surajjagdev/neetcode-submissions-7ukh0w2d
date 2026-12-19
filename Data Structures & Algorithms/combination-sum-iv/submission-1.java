class Solution {
    int dfs(int[] nums, int target, HashMap<Integer, Integer> mp) {
        if(target == 0) {
            return 1;
        }

        if(mp.get(target) != null) {
            return mp.get(target);
        }

        if(target < 0) {
            return 0;
        }

        int count = 0;

        for(int i = 0; i < nums.length; i++) {
            count += dfs(nums, target - nums[i], mp);
        }

        mp.put(target, count);

        return count;
    }

    public int combinationSum4(int[] nums, int target) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        return dfs(nums, target, mp);
    }
}