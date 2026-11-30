import java.util.*;
class Solution {
    public String[] solution(String[] expressions) {
        List<String> answer = new ArrayList<>();
        List<Integer> idxList = new ArrayList<>();
        int len = expressions.length;
        int minDigit = 0;
        
        // 수식의 위치가 정해져있으니 숫자만 빼서 최대 진수 미리 구하기
        for(int i = 0; i < len; i++){
            String[] arr = expressions[i].split(" ");
                
            for(int j = 0; j < 5; j += 2){
                String[] n = arr[j].split("");
                for(String m : n){
                    if(m.equals("X")) {idxList.add(i);  continue;}
                    minDigit = Math.max(Integer.parseInt(m), minDigit);
                }
            }
        }
        
        List<Integer> digitList = new ArrayList<>();
        
        // 이제 진수 하나씩 해서 숫자 맞는거 찾는거임
        for(int k = minDigit + 1; k <= 9; k++){
            boolean check = true;
            
            for(int i = 0; i < len; i++){
                String[] arr = expressions[i].split(" ");
                if(arr[4].equals("X")) continue;
                // 0 2 4에서 각 숫자자리에 맞게 k 곱하면 되겠네 그리고 0 + 2 -> 4가되야하네
                int n0 = calculate(arr[0], k);
                int n2 = calculate(arr[2], k);
                int n4 = calculate(arr[4], k);
                
                int result = arr[1].equals("+") ? n0 + n2 : n0 - n2;
                if(result != n4) {
                    check= false;
                    break;
                }
            }
            if(check) digitList.add(k);
        }
        
        for(int idx : idxList){
            Set<String> check = new HashSet<>();
            String[] arr = expressions[idx].split(" ");
            for(int d : digitList){
                int n0 = calculate(arr[0], d);
                int n2 = calculate(arr[2], d);
                int result = arr[1].equals("+") ? n0 + n2 : n0 - n2;
                
                check.add(Integer.toString(result, d));
            }
            String temp = arr[0] + " " + arr[1] + " " + arr[2] + " " + arr[3] + " ";
            if(check.size() > 1) temp += "?";
            else temp += String.valueOf(check.iterator().next());
            answer.add(temp);
        }
        return answer.toArray(new String[0]);
    }
    
    int calculate(String s, int k){
        String[] arr = s.split("");
        int l = arr.length;
        int sum = 0;
        
        for(int i = 0; i < l; i++){
            sum +=  Math.pow(k, l - 1 - i) * Integer.parseInt(arr[i]);
        }
        
        return sum;
    }
}