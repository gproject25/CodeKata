public class Solution {
    public int solution(int n, int k) {
        int answer = 0;

        String kInt = Integer.toString(n,k);
        String[] numbers = kInt.split("0");

        for (String number : numbers) {
            if (number.isEmpty()) {
                continue;
            }

            long num = Long.parseLong(number);

            if (num < 2) {
                continue;
            }

            boolean isPrime = true;
            for (long i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                answer++;
            }
        }

        return answer;
    }
    
    public static void main(String[] args) {
        Solution s = new Solution();

        System.out.println(s.solution(437674, 3));
    }
}
