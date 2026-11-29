class Solution {
    public int[] solution(long[] numbers) {
        int len = numbers.length;
        int[] answer = new int[len];
        
        for(int i = 0; i < len; i++){
            String s = "";
            long n = numbers[i];
            
            while(n > 0){
                long rest = n % 2;
                s = String.valueOf(rest) + s;
                n = n / 2;
            }
            
            int l = 1;
            while(l < s.length()){
                l = l * 2 + 1;
            }
            
            while(s.length() < l){
                s = "0" + s;
            }
            
            if(check(s, 0, l - 1)) answer[i]++;
        }
        
        return answer;
    }
    
    boolean check(String s, int left, int right){
        if(left == right) return true;
        
        int mid = (left + right) / 2;
        int leftMid = (left + mid - 1) / 2;
        int rightMid = (right + mid + 1) / 2;
        
        if(s.charAt(mid) == '0'){    
            if(s.charAt(leftMid) == '1' || s.charAt(rightMid) == '1') return false;
        }
        
        return check(s, left, mid - 1) && check(s, mid + 1, right);
    }
}