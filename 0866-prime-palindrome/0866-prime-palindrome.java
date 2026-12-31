class Solution {
    public int primePalindrome(int n) {
        if (n >= 8 && n <= 11) return 11;

        for (int k = 1; k < 100000; k++) {
            String s = Integer.toString(k);
            String rev = new StringBuilder(s.substring(0, s.length() - 1)).reverse().toString();
            int pal = Integer.parseInt(s + rev);
            
            if (pal >= n && isPrime(pal)) {
                return pal;
            }
        }
        return -1;
    }

    private boolean isPrime(int x) {
        if (x < 2) return false;
        if (x == 2) return true;
        if (x % 2 == 0) return false;
        for (int i = 3; i * i <= x; i += 2) {
            if (x % i == 0) return false;
        }
        return true;
    }
}
