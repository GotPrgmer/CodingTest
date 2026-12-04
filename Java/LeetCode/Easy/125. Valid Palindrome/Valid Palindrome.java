class Solution {
    public boolean isPalindrome(String s) {
        // 공백이나 알파벳이 아닌 것들 제거
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(Character.isLetter(c) || Character.isDigit(c)){
                sb.append(Character.toLowerCase(c));
            }
        }
        s = sb.toString();
        System.out.println(s);
        int st = 0;
        int ed = s.length()-1;
        boolean isPalindrome = true;
        while(st <= ed){
            if(s.charAt(st) == s.charAt(ed)){
                st += 1;
                ed -= 1;
            }
            else{
                isPalindrome = false;
                break;
            }
        }
        
        return isPalindrome;
}
}