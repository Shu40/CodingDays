class Solution {
    public String findTheString(int[][] lcp) {
        int n = lcp.length;
        
        // Step 1: Check diagonal
        for (int i = 0; i < n; i++) {
            if (lcp[i][i] != n - i) return "";
        }
        
        char[] res = new char[n];
        Arrays.fill(res, '#');
        
        char ch = 'a';
        
        // Step 2: Build string
        for (int i = 0; i < n; i++) {
            if (res[i] == '#') {
                if (ch > 'z') return "";
                
                for (int j = i; j < n; j++) {
                    if (lcp[i][j] > 0) {
                        res[j] = ch;
                    }
                }
                ch++;
            }
        }
        
        // Step 3: Validate LCP
        int[][] calc = new int[n][n];
        
        for (int i = n - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                if (res[i] == res[j]) {
                    if (i == n - 1 || j == n - 1)
                        calc[i][j] = 1;
                    else
                        calc[i][j] = calc[i + 1][j + 1] + 1;
                } else {
                    calc[i][j] = 0;
                }
                
                if (calc[i][j] != lcp[i][j]) return "";
            }
        }
        
        return new String(res);
    }
}