class Solution {
    public int leastInterval(char[] tasks, int n) {
        Map<Character, Integer> counts = new HashMap<>();
        int maxCount = 0;

        for (char task : tasks) {
            int count = counts.getOrDefault(task, 0) + 1;
            counts.put(task, count);
            maxCount = Math.max(maxCount, count);
        }

        int tasksWithMaxCount = 0;
        for (int count : counts.values()) {
            if (count == maxCount) {
                tasksWithMaxCount++;
            }
        }

        int intervalsByCooldown = (maxCount - 1) * (n + 1) + tasksWithMaxCount;
        return Math.max(tasks.length, intervalsByCooldown);
    }
}
   