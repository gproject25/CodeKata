import java.util.HashMap;
import java.util.Map;

class Solution {
    public int solution(int[] topping) {
        int answer = -1;

        Map<Integer, Integer> right = new HashMap<>();
        Map<Integer, Integer> left = new HashMap<>();


        for(int t : topping) {
            right.put(t, right.getOrDefault(t, 0) + 1);
        }

        for(int t : topping) {
            left.put(t, getOrDefault(t,0) + 1);
            right.put(t,right.get(t)-1);

            if(right.get(t) == 0) {
                right.remove(t);
            }

            if(left.size() == right.size()) {
                answer++;
            }
        }

        return answer;
    }
    public static void main(String[] args) {
        Solution s = new Solution();

        int[] toppings = {1,2,1,3,1,4,1,2};
        System.out.println(s.solution(toppings));
    }
}