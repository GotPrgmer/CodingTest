class Solution {
    public int longestPalindrome(String s) {
        int[] alpha = new int[52];
        //알파벳 수 세기
        for( char c : s.toCharArray()){
            if(c - 0 >=97){
                alpha[c - 97] += 1;
            }
            else{
                alpha[c - 65 + 26] += 1;
            }
        }
        
        // 홀수인 알파벳 종류 세기
        int k = 0;
        for(int i=0;i<52;i++){
            if(alpha[i] % 2 == 1){
                k += 1;
            }
        }
        if(k == 0){
            return s.length();
        }
        return s.length() - k + 1;
    }
}