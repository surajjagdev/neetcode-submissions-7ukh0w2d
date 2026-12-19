class Solution {
    void dfs(int index, int [] nums, int target,
        List<Integer> path, List<List<Integer>> res
    ) {
        if(target == 0) {
            res.add(new ArrayList<>(path));
            return;
        }

        if(target < 0) {
            return;
        }

        for(int i = index; i < nums.length; i++) {
            if(i > index && nums[i] == nums[i - 1]) {
                continue;
            }

            path.add(nums[i]);
            dfs(i + 1, nums, target - nums[i], path, res);
            path.remove(path.size() - 1);
        }
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        // sort the input
        Arrays.sort(candidates);
        List<List<Integer>> res = new ArrayList<>();

        dfs(0, candidates, target, new ArrayList<Integer>(),res);

        return res;
    }
}
