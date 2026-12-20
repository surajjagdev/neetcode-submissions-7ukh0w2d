class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] res = new int[nums.length - k + 1];

        // keep the index in the double ended queue
        Deque<Integer> q = new ArrayDeque<>();
        int left = 0;

        // we can have a deque. 
        for(int right = 0; right < nums.length; right++) {
            int num = nums[right];

            // from the back lets remove all elements that are less than current number

            while(!q.isEmpty() && nums[q.peekLast()] <= num) {
                // remove the element at the back of the deque
                q.pollLast();
            }

            // push current element to deque
            q.offerLast(right);

            // remove any item outside the current index
            while(!q.isEmpty() && q.peekFirst() < left) {
                q.pollFirst();
            }

            if(right - left + 1 >= k) {
                res[left++] = nums[q.peekFirst()]; 
            }
        }

        return res;
    }
}
