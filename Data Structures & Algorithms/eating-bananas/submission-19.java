class Solution {
    int getMax(int[] nums){
        int c = 0;

        for(int num: nums) {
            c = Math.max(c, num);
        }

        return c;
    }

    boolean canEat(int speed, int[] piles, int hours) {
        long totalHours = 0;

        // we need a math.ceil
        for(int pile: piles) {
            totalHours += (long) (Math.ceil((double) pile/speed));
        }

        return totalHours <= (long) hours;
    }

    public int minEatingSpeed(int[] piles, int h) {
        // get the minimum k to eat all bananas within h hours
        // the minimum speed is 1
        // and the fastest speed we can do the max from piles

        int left = 1;
        int right = getMax(piles);
        int minK = Integer.MAX_VALUE;


        while(left <= right) {
            int mid = left + (right - left) / 2;

            // with this speed can we eat all the bananas
            // if we can eat at this speed then we should 
            // reduce right, other we need to increase left
            if(canEat(mid, piles, h)) {
                minK = Math.min(minK, mid);
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return minK == Integer.MAX_VALUE ? - 1: minK;
    }
}
