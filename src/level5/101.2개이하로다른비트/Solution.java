import java.util.Arrays;

public class Solution {
    public long[] solution(long[] numbers) {
        long[] answer = new long[numbers.length];

        for(int i=0; i<numbers.length; i++) {
            long num = numbers[i];
        
            //짝수
            if(num%2 == 0) {
                answer[i] = num+1;
            }
            else{ //홀수 
                // NOT 연산자 적용
                // 0111 -> 1000
        
                int numZeros = Long.numberOfTrailingZeros(~num);
                answer[i] = num + (1L << (numZeros -1));
            }
        }


        return answer;
    }
    public static void main(String[] args) {
        Solution s = new Solution();
        long[] numbers = {2,7};

        System.out.println(Arrays.toString(s.solution(numbers)));
    }

}
