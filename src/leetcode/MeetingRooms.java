/**
 * https://leetcode.com/problems/meeting-rooms/description/
 *
 * Output:
 * ------
 * false
 * true
 */

import java.util.Arrays;

public class MeetingRooms {
    public boolean canAttendMeetings(int[][] intervals) {
        if (0 == intervals.length) {
            return true;
        }
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));
        int start = intervals[0][0];
        int end = intervals[0][1];

        for (int i = 1; i < intervals.length; i++) {
            if (end > intervals[i][0]) {
                return false;
            }
            end = Math.max(end, intervals[i][1]);
        }

        return true;
    }

    public static void main(String[] args) {
        int[][] intervals = {{0,30},{5,10},{15,20}};
        System.out.println(new MeetingRooms().canAttendMeetings(intervals));
        int[][] intervals2 = {{7,10},{2,4}};
        System.out.println(new MeetingRooms().canAttendMeetings(intervals2));
    }
}

