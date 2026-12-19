class Solution {
    int dfs(int index, int[] coins, int amount, HashMap<String, Integer> mp) {
        if(amount == 0) {
            return 0;
        }

        if(amount < 0 || index >= coins.length) {
            return Integer.MAX_VALUE;
        }

        String key = String.format("%d,%d", index, amount);

        if(mp.get(key) != null) {
            return mp.get(key);
        }

        int res = Integer.MAX_VALUE;
        int take = dfs(index, coins, amount - coins[index], mp);
        int skip = dfs(index + 1, coins, amount, mp);

        // take the minimum between the two
        if(take != Integer.MAX_VALUE) {
            take += 1;
        }

        res = Math.min(res, take);
        res = Math.min(res, skip);

        mp.put(key, res);

        return mp.get(key);
    }

    public int coinChange(int[] coins, int amount) {
        // can take the coin or not
        HashMap<String, Integer> mp = new HashMap<>();

        int result = dfs(0, coins, amount, mp);

        return result != Integer.MAX_VALUE ? result : -1;
    }
}
