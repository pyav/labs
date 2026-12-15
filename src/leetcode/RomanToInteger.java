/**
 * https://leetcode.com/problems/roman-to-integer
 *
 * Output:
 * ------
 * 3
 * 58
 * 1994
 */

import java.util.HashMap;
import java.util.Map;

public class RomanToInteger {
    public int romanToInt(String s) {
        Map<Character, Integer> map = new HashMap<>();
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);

        int sum = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'I' && i != s.length()-1 && (s.charAt(i+1) == 'V' || s.charAt(i+1) == 'X')) {
                sum--;
                continue;
            } else if (s.charAt(i) == 'X' && i != s.length()-1 && (s.charAt(i+1) == 'L' || s.charAt(i+1) == 'C')) {
                sum -= 10;
                continue;
            } else if (s.charAt(i) == 'C' && i != s.length()-1 && (s.charAt(i+1) == 'D' || s.charAt(i+1) == 'M')) {
                sum -= 100;
                continue;
            }
            sum += map.get(s.charAt(i));
        }

        return sum;
    }

    public static void main(String[] args) {
        System.out.println(new RomanToInteger().romanToInt("III"));
        System.out.println(new RomanToInteger().romanToInt("LVIII"));
        System.out.println(new RomanToInteger().romanToInt("MCMXCIV"));
    }
}

