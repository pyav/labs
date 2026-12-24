/**
 * https://leetcode.com/problems/meeting-rooms-ii/
 *
 * Output:
 * ------
 * 2
 * 1
 * 2
 * 1
 */

import java.util.Arrays;
import java.util.PriorityQueue;

public class MeetingRoomsII {
    public int minMeetingRooms(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int[] interval : intervals) {
            if (!pq.isEmpty() && pq.peek() <= interval[0]) {
                pq.poll();
            }
            pq.offer(interval[1]);
        }

        return pq.size();
    }

    public static void main(String[] args) {
        int[][] intervals = {{0,30},{5,10},{15,20}};
        System.out.println(new MeetingRoomsII().minMeetingRooms(intervals));
        int[][] intervals2 = {{7,10},{2,4}};
        System.out.println(new MeetingRoomsII().minMeetingRooms(intervals2));
        int[][] intervals3 = {{0,30},{5,10},{15,20},{20,30}};
        System.out.println(new MeetingRoomsII().minMeetingRooms(intervals3));
        int[][] intervals4 = {{13,15},{1,13}};
        System.out.println(new MeetingRoomsII().minMeetingRooms(intervals4));
    }
}

