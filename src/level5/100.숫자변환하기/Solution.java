import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

public class Solution {
    public int solution(int x, int y, int n) {
        Queue<Integer> queue = new LinkedList<>();
        Set<Integer> visited = new HashSet<>();

        queue.offer(x);
        visited.add(x);

        int count = 0;

        while(!queue.isEmpty()) {
            int size = queue.size();

            for(int i=0; i<size; i++) {
                int current = queue.poll();

                if(current == y) {
                    return count;
                }

                int[] next = {
                    current+n,
                    current*2,
                    current*3
                };

                for(int num : next) {
                    if(num<=y && visited.add(num)) {
                        queue.offer(num);
                    }
                }
            }

            count ++;
        }

        return -1;
    }
    public static void main(String[] args) {
        Solution s = new Solution();

        System.out.println(s.solution(10,40,5));
        System.out.println(s.solution(10,40,30));


    }
}
