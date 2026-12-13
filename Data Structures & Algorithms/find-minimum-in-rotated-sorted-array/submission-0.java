class Solution {
    public int findMin(int[] nums) {
        int result = Integer.MAX_VALUE;

        int leftPointer = 0;
        int rightPointer = nums.length - 1;

        while (leftPointer <= rightPointer) {
            int pointer = leftPointer + (rightPointer - leftPointer) / 2;
            int currentElement = nums[pointer];
            // Case 1: elements between [left, pointer] are sorted, meaning rotation happened somewhere in the right
            if (nums[leftPointer] <= currentElement) {
                result = Math.min(result, nums[leftPointer]);
                leftPointer = pointer + 1;
            }
            // Case 2: left subarray is not sorted, meaning minimum is somewhere inside
            else {
                result = Math.min(result, currentElement);
                rightPointer = pointer - 1;
            }
        }

        return result;
        
    }
}
