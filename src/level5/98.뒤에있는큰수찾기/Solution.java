import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class Solution {
    public int[] solution(int[] numbers) {
        int[] answer = new int[numbers.length];
        Deque<Integer> stack = new ArrayDeque<>();
        Arrays.fill(answer, -1);

        for (int i = 0; i < numbers.length; i++) {
            while (!stack.isEmpty() && numbers[stack.peek()] < numbers[i]) {
                int topIdx = stack.pop();
                answer[topIdx] = numbers[i];
            }
            stack.push(i);
        }

        return answer;
    }
    
    public static void main(String[] args) {
        Solution s = new Solution();

        int[] numbers = {2,3,3,5};

        System.out.println(Arrays.toString(s.solution(numbers)));
    }
}
