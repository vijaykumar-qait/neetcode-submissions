class TimeMap {

    private static class TimeEntry {
        Integer timestamp;
        String value;
        TimeEntry( Integer timestamp, String value ) {
            this.timestamp = timestamp;
            this.value = value;
        }

    }

    Map<String, List<TimeEntry>> map = new HashMap<>();

    public TimeMap() {
        
    }
    
    public void set(String key, String value, int timestamp) {
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(new TimeEntry(timestamp, value));
        
    }
    
    public String get(String key, int timestamp) {
        List<TimeEntry> entries = map.getOrDefault(key, new ArrayList<>());

        int left = 0;
        int right = entries.size()-1;
        String result = "";

        while (left <= right) {
            int mid = (left+right)/2;
            TimeEntry entry = entries.get(mid);

            if ( entry.timestamp <= timestamp ) {
                result = entry.value;
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }
        return result;
    }
}
