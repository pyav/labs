/**
 * https://leetcode.com/problems/design-hit-counter/description/
 *
 * Output:
 * ------
 * 3
 * 4
 * 3
 */

import java.util.*;

public class HitCounter {
    private NavigableMap<Integer, Integer> map = null;

    public HitCounter() {
        this.map = new TreeMap<>();
    }

    public void hit(int timestamp) {
        map.put(timestamp, map.getOrDefault(timestamp, 0) + 1);
    }

    public int getHits(int timestamp) {
        int count = 0;
        for (int i = timestamp - 300 + 1; i <= timestamp; i++) {
            count += map.getOrDefault(i, 0);
        }
        return count;
    }

    public static void main(String[] args) {
        HitCounter obj = new HitCounter();
        obj.hit(1);
        obj.hit(2);
        obj.hit(3);
        System.out.println(obj.getHits(4));
        obj.hit(300);
        System.out.println(obj.getHits(300));
        System.out.println(obj.getHits(301));
    }
}

