/**
 * https://leetcode.com/problems/length-of-the-longest-alphabetical-continuous-substring/
 *
 * Output:
 * ------
 * 2
 * 5
 * 3
 * 6
 * 1
 */

public class LongestAlphabeticalSubstring {
    public int longestContinuousSubstring(String s) {
        int len = 1, count = 1;

        for (int i = s.length()-2; i >= 0; i--) {
            if (s.charAt(i)+1 == s.charAt(i+1)) {
                count++;
            } else {
                count = 1;
            }
            len = Math.max(count, len);
        }

        return len;
    }

    public static void main(String[] args) {
        System.out.println(new LongestAlphabeticalSubstring().longestContinuousSubstring("abacaba"));
        System.out.println(new LongestAlphabeticalSubstring().longestContinuousSubstring("abcde"));
        System.out.println(new LongestAlphabeticalSubstring().longestContinuousSubstring("abtcdez"));
        System.out.println(new LongestAlphabeticalSubstring().longestContinuousSubstring("abtuvwcdefgh"));
        System.out.println(new LongestAlphabeticalSubstring().longestContinuousSubstring("a"));
    }
}

