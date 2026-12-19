class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> mp = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];

            // is diff in the map ?
            if(mp.get(diff) != null) {
                return new int[]{mp.get(diff), i};
            }

            // add to mp
            mp.put(nums[i], i);
        }

        return new int[]{};
    }
}
