import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;
import java.util.HashMap;

public class Solution {
    public int[] solution(int[] fees, String[] records) {
        int end = toMinutes("23:59");
        Map<String, Integer> parking = new HashMap<>();
        Map<String, Integer> totalParkingTime = new TreeMap<>();

        for(int i=0; i<records.length; i++){
            String[] record = records[i].split(" ");
            String time = record[0];
            String car = record[1];
            String parked = record[2];

            if(parked.equals("IN")){
                parking.put(car, toMinutes(time));
            }
            else{
                int parkingTime = toMinutes(time) - parking.get(car);
                totalParkingTime.put(car, totalParkingTime.getOrDefault(car, 0) + parkingTime);
                parking.remove(car);
            }
        }

        for(String car : parking.keySet()){
            int parkingTime = end - parking.get(car);
            totalParkingTime.put(car, totalParkingTime.getOrDefault(car, 0) + parkingTime);
        }

        int[] answer = new int[totalParkingTime.size()];
        int index = 0;

        for (Map.Entry<String, Integer> entry : totalParkingTime.entrySet()) {
            answer[index++] = calculateFee(entry.getValue(), fees);
        }

        return answer;
    }

    private int toMinutes(String time) {
        String[] parts = time.split(":");

        int hour = Integer.parseInt(parts[0]);
        int minute = Integer.parseInt(parts[1]);

        return hour * 60 + minute;
    }

    private int calculateFee(int totalTime, int[] fees) {
        if (totalTime <= fees[0]) {
            return fees[1];
        }

        int extraTime = totalTime - fees[0];
        int extraCount = (extraTime + fees[2] - 1) / fees[2];

        return fees[1] + extraCount * fees[3];
    }
        
    public static void main(String[] args) {
        Solution s = new Solution();

        int[] fees = {180,5000,10,600};
        String[] records = {"05:34 5961 IN",
                            "06:00 0000 IN",
                            "06:34 0000 OUT",
                            "07:59 5961 OUT",
                            "07:59 0148 IN",
                            "18:59 0000 IN",
                            "19:09 0148 OUT",
                            "22:59 5961 IN",
                            "23:00 5961 OUT"};

        System.out.println(Arrays.toString(s.solution(fees, records)));
    }
}
