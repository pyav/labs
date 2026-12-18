/**
 * https://leetcode.com/problems/unique-number-of-occurrences/
 *
 * Output:
 * ------
 * true
 * false
 * true
 */

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class UniqueOccurrence {
    public boolean uniqueOccurrences(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }
        Set<Integer> set = new HashSet<>();
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (set.contains(entry.getValue())) {
                return false;
            }
            set.add(entry.getValue());
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(new UniqueOccurrence().uniqueOccurrences(new int[]{1,2,2,1,1,3}));
        System.out.println(new UniqueOccurrence().uniqueOccurrences(new int[]{1,2}));
        System.out.println(new UniqueOccurrence().uniqueOccurrences(new int[]{-3,0,1,-3,1,1,1,-3,10,0}));
    }
}

