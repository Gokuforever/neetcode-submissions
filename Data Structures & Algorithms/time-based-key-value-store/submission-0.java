class TimeMap {

    public class TimeStampValue {
        private String value;
        private int timeStamp;

        public TimeStampValue(String value, int timeStamp) {
            this.value = value;
            this.timeStamp = timeStamp;
        }
    }

    private Map<String, List<TimeStampValue>> valueMap;

    public TimeMap() {
        valueMap = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if (!valueMap.containsKey(key)) {
            valueMap.put(key, new ArrayList<>());
        }
        valueMap.get(key).add(new TimeStampValue(value, timestamp));
    }
    
    public String get(String key, int timestamp) {
        if (!valueMap.containsKey(key)) return "";

        List<TimeStampValue> timeStampValues = valueMap.get(key);
        return binarySearch(timeStampValues, timestamp)
            .map(val -> val.value)
            .orElse("");    
    }

    private Optional<TimeStampValue> binarySearch(List<TimeStampValue> list, int target) {
        int left = 0;
        int right = list.size() - 1;
        int match = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (list.get(mid).timeStamp <= target) {
                match = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        if (match == -1) {
            return Optional.empty();
        }
        return Optional.of(list.get(match));
    }
}
