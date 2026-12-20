class Solution {
    public int[] twoSum(int[] numbers, int target) {
        // The array is already sorted, so we can do a 2 pointer approach

        int left = 0;
        int right = numbers.length - 1;

        // we start the pointers at the opposite ends and see if the sum
        // of the 2 elements is equal to the target
        // if it is we can return the indexes of left + 1, right + 1
        // The indexes can't meet
        int res[] = new int[2];

        while(left < right) {
            int currSum = numbers[left] + numbers[right];

            if(currSum == target) {
                res[0] = left + 1;
                res[1] = right + 1;

                return res;
            } else if(currSum < target) {
                left++;
            } else {
                right--;
            }
        }

        return res;
    }
}
