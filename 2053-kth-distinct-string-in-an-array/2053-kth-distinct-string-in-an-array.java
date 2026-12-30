import java.util.*;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> countMap = new HashMap<>();
        
        for (String s : arr) {
            countMap.put(s, countMap.getOrDefault(s, 0) + 1);
        }
        
        List<String> distinct = new ArrayList<>();
        for (String s : arr) {
            if (countMap.get(s) == 1) {
                distinct.add(s);
            }
        }
        if (distinct.size() >= k) {
            return distinct.get(k - 1);
        }
        return "";
    }
}