class Solution {
    public int search(int[] nums, int target) {
        int leftPointer = 0;
        int rightPointer = nums.length - 1;

        while (leftPointer <= rightPointer) {
            int pointer = leftPointer + (rightPointer - leftPointer) / 2;
            int current = nums[pointer];

            if (nums[leftPointer] <= current) { // TODO: why is equality operator required here?
                // Left half is sorted
                if (nums[leftPointer] <= target && target < current) {
                    // element is within this left half
                    rightPointer = pointer - 1;
                } else if (target == current) {
                    return pointer;
                } else {
                    // left is sorted, but target is outside this window
                    leftPointer = pointer + 1;
                }
            } else {
                // right half is sorted
                if (current < target && target <= nums[rightPointer]) {
                    leftPointer = pointer + 1;
                } else if (target == current) {
                    return pointer;
                } else {
                    rightPointer = pointer - 1;
                }
            }
        }

        return -1;
    }
}
