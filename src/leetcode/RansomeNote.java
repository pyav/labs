/**
 * https://leetcode.com/problems/ransom-note/description
 *
 * Output:
 * ------
 * false
 * false
 * true
 */

public class RansomeNote {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] count = new int[26];
        for (int i = 0; i < magazine.length(); i++) {
            count[magazine.charAt(i) - 'a']++;
        }
        for (int i = 0; i < ransomNote.length(); i++) {
            count[ransomNote.charAt(i) - 'a']--;
        }
        for (int i = 0; i < count.length; i++) {
            if (count[i] < 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(new RansomeNote().canConstruct("a", "b"));
        System.out.println(new RansomeNote().canConstruct("aa", "ab"));
        System.out.println(new RansomeNote().canConstruct("aa", "aab"));
    }
}

