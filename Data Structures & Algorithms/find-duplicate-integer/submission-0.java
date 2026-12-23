class Solution {
    public int findDuplicate(int[] nums) {
        int slowIndex = 0;
        int fastIndex = 0;

        while (true) {
            slowIndex = nums[slowIndex];
            fastIndex = nums[nums[fastIndex]];
            if (slowIndex == fastIndex) {
                break;
            }
        }

        int pointer = 0;
        while (true) {
            slowIndex = nums[slowIndex];
            pointer = nums[pointer];
            if (slowIndex == pointer) {
                return slowIndex;
            }
        }
    }
}
