/**
 * https://leetcode.com/problems/logger-rate-limiter
 *
 * Output:
 * ------
 * true
 * true
 * false
 * false
 * false
 * true
 */

import java.util.*;

public class LoggerRateLimiter {
    private Map<String, Integer> map = null;

    public LoggerRateLimiter() {
        this.map = new HashMap<>();
    }

    public boolean shouldPrintMessage(int timestamp, String message) {
        if (map.containsKey(message)) {
            int val = map.get(message);
            if (val + 10 <= timestamp) {
                map.put(message, timestamp);
                return true;
            }
        } else {
            map.put(message, timestamp);
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        LoggerRateLimiter obj = new LoggerRateLimiter();
        System.out.println(obj.shouldPrintMessage(1, "foo"));
        System.out.println(obj.shouldPrintMessage(2, "bar"));
        System.out.println(obj.shouldPrintMessage(3, "foo"));
        System.out.println(obj.shouldPrintMessage(8, "bar"));
        System.out.println(obj.shouldPrintMessage(10, "foo"));
        System.out.println(obj.shouldPrintMessage(11, "foo"));
    }
}

