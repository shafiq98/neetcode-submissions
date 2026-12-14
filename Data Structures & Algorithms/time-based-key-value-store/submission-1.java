class TimeMap {
    private final Map<String, List<String>> keyToValueListMap = new HashMap<>();
    private final Map<String, List<Integer>> keyToTimestampsMap = new HashMap<>();

    public TimeMap() {
    }

    public void set(String key, String value, int timestamp) {
        List<String> values = keyToValueListMap.getOrDefault(key, new ArrayList<>());
        values.add(value);
        List<Integer> timestamps = keyToTimestampsMap.getOrDefault(key, new ArrayList<>());
        timestamps.add(timestamp);

        keyToValueListMap.put(key, values);
        keyToTimestampsMap.put(key, timestamps);
    }

    public String get(String key, int timestamp) {
        List<Integer> timestamps = keyToTimestampsMap.getOrDefault(key, Collections.emptyList());
        int targetIndex = -1;
        if (Objects.isNull(timestamps) || timestamps.isEmpty()) {
            return "";
        } else if (timestamp > timestamps.getLast()) {
            targetIndex = timestamps.size() - 1;
        } else {
            int leftPointer = 0;
            int rightPointer = timestamps.size() - 1;
            while (leftPointer <= rightPointer) {
                int pointer = leftPointer + (rightPointer - leftPointer) / 2;
                int current = timestamps.get(pointer);

                if (current <= timestamp) {
                    targetIndex = pointer;
                    leftPointer = pointer + 1;
                } else {
                    rightPointer = pointer - 1;
                }
            }
        }

        if (targetIndex != -1) {
            return keyToValueListMap.get(key).get(targetIndex);
        }
        return "";
    }
}
