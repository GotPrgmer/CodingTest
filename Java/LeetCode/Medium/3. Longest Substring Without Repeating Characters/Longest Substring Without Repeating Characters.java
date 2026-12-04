class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> map = new HashMap<>();
        int left = 0;
        int ans = 0;
        for(int i=0 ; i<s.length(); i++){
            // 현재 인덱스의 글자가 이전에 있었다면 해당 인덱스 + 1을 현재 인덱스로 갱신
            if(map.containsKey(s.charAt(i))){
                left = Math.max(left, map.get(s.charAt(i)) + 1);
                // 값 갱신
            }
            map.put(s.charAt(i), i);
            // 없었다면 그대로 ans만 갱신
            ans = Math.max(ans, i - left + 1);
            System.out.println(left);
        } 
        return ans;
    }
}