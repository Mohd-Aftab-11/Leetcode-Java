class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        int INF = m + 1;
        
        int[] pref = new int[n + 1];
        java.util.Arrays.fill(pref, INF);
        pref[0] = 0;
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) j++;
            if (j < m) {
                pref[i + 1] = j + 1;
                j++;
            } else {
                break;
            }
        }
        if (pref[n] != INF) return true;
        
        int[] suf = new int[n + 1];
        java.util.Arrays.fill(suf, -1);
        suf[n] = m;
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            if (j >= 0) {
                suf[i] = j;
                j--;
            } else {
                break;
            }
        }
        
        for (int k = 0; k < n; k++) {
            if (pref[k] != INF && suf[k + 1] != -1 && pref[k] < suf[k + 1]) {
                return true;
            }
        }
        return false;
    }
}