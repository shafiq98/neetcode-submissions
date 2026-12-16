class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        if (nums1.length == 0) {
            int midPoint = Math.floorDiv(nums2.length, 2);
            if (nums2.length % 2 == 0) {
                return ((double) nums2[midPoint] + (double) nums2[midPoint - 1]) / 2;
            } else {
                return nums2[midPoint];
            }
        }

        if (nums2.length == 0) {
            int midPoint = Math.floorDiv(nums1.length, 2);
            if (nums1.length % 2 == 0) {
                return ((double) nums1[midPoint] + (double) nums1[midPoint - 1]) / 2;
            } else {
                return nums1[midPoint];
            }
        }
        int totalLength = nums1.length + nums2.length;
        int halfLength = Math.floorDiv(totalLength, 2);

        int leftPointer = 0;
        int rightPointer = nums1.length - 1;

        while (true) {
            int nums1Pointer = leftPointer + Math.floorDiv(rightPointer - leftPointer, 2);
            int nums2Pointer = halfLength - nums1Pointer - 2; // TODO: Why  - 2?

            int nums1LargestElementInLeftHalf = nums1Pointer >= 0 ? nums1[nums1Pointer] : Integer.MIN_VALUE;
            int nums1SmallestElementInRightHalf = nums1Pointer + 1 < nums1.length ? nums1[nums1Pointer + 1] : Integer.MAX_VALUE;

            int nums2LargestElementInLeftHalf = nums2Pointer >= 0 ? nums2[nums2Pointer] : Integer.MIN_VALUE;
            int nums2SmallestElementInRightHalf = nums2Pointer + 1 < nums2.length ? nums2[nums2Pointer + 1] : Integer.MAX_VALUE;

            if (nums1LargestElementInLeftHalf <= nums2SmallestElementInRightHalf && nums2LargestElementInLeftHalf <= nums1SmallestElementInRightHalf) {
                // if total length is odd, return middle number nicely
                if (totalLength % 2 == 0) {
                    double leftMax = Math.max(nums1LargestElementInLeftHalf, nums2LargestElementInLeftHalf);
                    double rightMin = Math.min(nums1SmallestElementInRightHalf, nums2SmallestElementInRightHalf);
                    return (rightMin + leftMax) / 2;
                } else {
                    return Math.min(nums1SmallestElementInRightHalf, nums2SmallestElementInRightHalf);
                }
            } else if (nums1LargestElementInLeftHalf > nums2SmallestElementInRightHalf) {
                rightPointer = nums1Pointer - 1;
            } else {
                leftPointer = nums1Pointer + 1;
            }
        }
    }
}
