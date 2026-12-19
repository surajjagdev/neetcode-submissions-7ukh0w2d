class Solution {
    void dfs(int[] nums, int target, List<Integer> path, List<List<Integer>> res, int index) {
        if(target == 0) {
            res.add(new ArrayList<>(path));
            return;
        }
        if(target < 0) {
            return;
        }

        for(int i = index; i < nums.length; i++) {
            path.add(nums[i]);
            dfs(nums, target - nums[i], path, res, i);
            path.remove(path.size() - 1);
        }
    }

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();

        dfs(nums, target, new ArrayList<>(), res, 0);

        return res;
    }
}
