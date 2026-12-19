class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> mp = new HashSet<Integer>();

        for(int num: nums) {
            if(mp.contains(num)) {
                return true;
            }

            mp.add(num);
        }

        return false;
    }
}