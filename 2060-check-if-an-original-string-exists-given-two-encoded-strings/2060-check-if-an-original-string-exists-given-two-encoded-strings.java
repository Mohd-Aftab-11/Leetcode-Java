import java.util.*;

class Solution {
    private String s1;
    private String s2;
    private Map<String, Boolean> memo;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.memo = new HashMap<>();

        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (memo.containsKey(key)) {
            return memo.get(key);
        }
        boolean possible = false;

        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int value = 0;

            for (int next = i; next < s1.length() && Character.isDigit(s1.charAt(next)); next++) {
                value = value * 10 + (s1.charAt(next) - '0');

                if (dfs(next + 1, j, diff + value)) {
                    possible = true;
                    break;
                }
            }
        }

        if (!possible && j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int value = 0;
            for (int next = j; next < s2.length()
                    && Character.isDigit(s2.charAt(next)); next++) {

                value = value * 10 + (s2.charAt(next) - '0');

                if (dfs(i, next + 1, diff - value)) {
                    possible = true;
                    break;
                }
            }
        }
        if (!possible && diff > 0 && j < s2.length() && Character.isLetter(s2.charAt(j))) {
            possible = dfs(i, j + 1, diff - 1);
        }
        if (!possible && diff < 0 && i < s1.length() && Character.isLetter(s1.charAt(i))) {

            possible = dfs(i + 1, j, diff + 1);
        }
        if (!possible && diff == 0 && i < s1.length() && j < s2.length() && Character.isLetter(s1.charAt(i)) && Character.isLetter(s2.charAt(j)) && s1.charAt(i) == s2.charAt(j)) {

            possible = dfs(i + 1, j + 1, 0);
        }
        memo.put(key, possible);
        return possible;
    }
}