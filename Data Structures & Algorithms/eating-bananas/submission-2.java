class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int largestPile = -1;

        for (int i : piles) {
            largestPile = Math.max(largestPile, i);
        }

        int leftPointer = 1;
        int rightPointer = largestPile;
        int minimumRateRequired = Integer.MAX_VALUE;

        while (leftPointer <= rightPointer) {
            int pointer = leftPointer + (rightPointer - leftPointer) / 2;
            boolean feasible = feasible(piles, h, pointer);

            if (feasible) {
                minimumRateRequired = Math.min(minimumRateRequired, pointer);
                rightPointer = pointer - 1;
            } else {
                // move leftPointer to pointer
                leftPointer = pointer + 1;
            }
        }
        return minimumRateRequired;
    }

    private boolean feasible(int[] piles, int h, int speed) {
        long totalHours = 0L;
        for (int i : piles) {
            totalHours += Math.ceilDiv(i, speed);
        }

//        log.info("Need {} hours to complete, with rate {}", totalHours, speed);
        return totalHours <= h;
    }
}
