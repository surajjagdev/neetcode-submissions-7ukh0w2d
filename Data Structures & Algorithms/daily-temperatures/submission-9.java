class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        // we can use a stack
        int[] res = new int[temperatures.length];

        // we use a stack, which can just keep the position of the index
        ArrayDeque<Integer> dq = new ArrayDeque<>();

        for(int i = 0; i < temperatures.length; i++) {
            int currTemp = temperatures[i];

            // while dq is not empty, see all temperatures from the end where they are less than current temp
            // and then we can set the index on res
            while(!dq.isEmpty() && temperatures[dq.peekLast()] < currTemp) {
                int lastIndex = dq.pollLast();
                res[lastIndex] = i - lastIndex;
            }

            // append current to the stack
            dq.offerLast(i);
        }

        return res;
    }
}
