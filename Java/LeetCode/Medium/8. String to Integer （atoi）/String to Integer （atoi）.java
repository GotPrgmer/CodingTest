class Solution {
    public int myAtoi(String s) {
        int i = 0;
        int n = s.length();
        int sign = 1;
        long result = 0;

        // 1. 선행 공백 제거
        while (i < n && s.charAt(i) == ' ') {
            i++;
        }

        // 2. 부호 확인
        if (i < n) {
            if (s.charAt(i) == '-') {
                sign = -1;
                i++;
            } else if (s.charAt(i) == '+') {
                i++;
            }
        }

        // 3. 숫자 변환
        while (i < n) {
            char c = s.charAt(i);

            if (c < '0' || c > '9') {
                break;
            }

            result = result * 10 + (c - '0');

            // 4. 정수 범위 검사
            if (result * sign > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }

            if (result * sign < Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }

            i++;
        }

        return (int) (result * sign);
    }
}