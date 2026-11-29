import java.util.*;

class Solution {
    public int[] solution(int[] fees, String[] records) {
        List<Integer> answer = new ArrayList<>();
        Map<String, Integer> inoutMap = new HashMap<>();
        Map<String, Integer> totalTimeMap = new HashMap<>();
        
        for(String r : records){
            String[] arr = r.split(" ");
            int time = toNum(arr[0]);
            String car = arr[1];
            
            if(arr[2].equals("IN")) inoutMap.put(car, time);
            else{
                int sum = time - inoutMap.get(car); // 주차장 있었던 시간 계산
                inoutMap.remove(car); // 삭제 시켜주고
                totalTimeMap.put(car, totalTimeMap.getOrDefault(car, 0) + sum); // 더해주기
            }
        }
        
        if(inoutMap.size() > 0){        
            for(String k : inoutMap.keySet()){
                int sum = toNum("23:59") - inoutMap.get(k);
                totalTimeMap.put(k, totalTimeMap.getOrDefault(k, 0) + sum); 
            }
        }
        List<String> keyList = new ArrayList<>(totalTimeMap.keySet());
        Collections.sort(keyList, (a, b) -> a.compareTo(b));
        
        for(String k : keyList){
            int time = totalTimeMap.get(k);
            if((time - fees[0]) <= 0) answer.add(fees[1]);
            else{
                int t = (time - fees[0]) / fees[2];
                if((time - fees[0]) % fees[2] > 0) t++;
            
                answer.add(fees[1] + t * fees[3]);
            }
        }
        
        
        return answer.stream().mapToInt(i -> i).toArray();
    }
    
    int toNum(String s){
        String[] arr = s.split(":");
        return Integer.parseInt(arr[0]) * 60 + Integer.parseInt(arr[1]);
    }
}