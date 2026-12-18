class Solution {
    void backtrack(int index, int n, int k, List<Integer> path,  List<List<Integer>> res) {
        if(path.size() == k) {
            res.add(new ArrayList<>(path));
            return;
        }

        for(int i = index; i <= n; i++) {
            path.add(i);
            backtrack(i + 1, n, k, path, res);
            path.remove(path.size() - 1);
        }
    }

    public List<List<Integer>> combine(int n, int k) {
        // from 1 -> n => [1, 2, 3]. Get all 
        // combinations of size k
        List<List<Integer>> res = new ArrayList<>();

        // backtracking
        backtrack(1, n, k, new ArrayList<>(), res);

        return res;
    }
}