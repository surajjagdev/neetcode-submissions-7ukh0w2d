class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> mp = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];

            // is diff in the map ?
            if(mp.get(diff) != null) {
                int prev = mp.get(diff);
                int[] res = {prev, i};

                return res;
            }

            // add to mp
            mp.put(nums[i], i);
        }

        return new int[]{};
    }
}
