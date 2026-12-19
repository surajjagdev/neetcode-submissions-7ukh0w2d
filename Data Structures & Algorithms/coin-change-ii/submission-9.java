class Solution {
    int dfs(int[] nums, int index, int amount, HashMap<String, Integer> mp) {
        if(amount == 0) {
            return 1;
        }

        String key = String.format("%d,%d", index, amount);

        if(mp.get(key) != null) {
            return mp.get(key);
        }

        int count = 0;

        for(int i = index; i < nums.length; i++) {
            if(amount - nums[i] >= 0) {
                count += dfs(nums, i, amount - nums[i], mp);
            }
        }

        mp.put(key, count);

        return count;
    }

    public int change(int amount, int[] coins) {
        HashMap<String, Integer> mp = new HashMap<>();
        return dfs(coins, 0, amount, mp);
    }
}
