public class Solution {
    public int solution(String word) {
        int answer = 0;
        int[] weights = {781,156,31,6,1};
        String vowels = "AEIOU";

        for(int i=0; i<word.length(); i++){
            int index = vowels.indexOf(word.charAt(i));

            answer += index * weights[i] + 1;
        }


        return answer;
    }
    
    public static void main(String[] args) {
        
        Solution s = new Solution();
        System.out.println(s.solution("AAAAE"));
        System.out.println(s.solution("AAAE"));
        System.out.println(s.solution("I"));
        System.out.println(s.solution("EIO"));        
    }
}
