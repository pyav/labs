/**
 * https://leetcode.com/problems/number-of-recent-calls/description
 *
 * Output:
 * ------
 * 1
 * 2
 * 3
 * 3
 */

import java.util.*;

public class RecentCounter {
    private NavigableMap<Integer, Integer> map = null;

    public RecentCounter() {
        map = new TreeMap<>();
    }

    public int ping(int t) {
        Integer previousKey = map.lowerKey(t);
        int cumulativeCount = 1;

        if (previousKey != null) {
            cumulativeCount += map.get(previousKey);
        }
        map.put(t, cumulativeCount);

        Integer lowerKey = map.lowerKey(t-3000);

        if (lowerKey != null) {
            return cumulativeCount - map.get(lowerKey);
        }
        return cumulativeCount;
    }

    public static void main(String[] args) {
        RecentCounter recentCounter = new RecentCounter();
        System.out.println(recentCounter.ping(1));
        System.out.println(recentCounter.ping(100));
        System.out.println(recentCounter.ping(3001));
        System.out.println(recentCounter.ping(3002));
    }
}
