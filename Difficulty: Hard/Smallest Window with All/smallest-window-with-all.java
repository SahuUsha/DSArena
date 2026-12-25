import java.util.*;

class Solution {
    public static String minWindow(String s, String p) {

        if (s.length() < p.length()) {
            return "";
        }

        HashMap<Character, Integer> map = new HashMap<>();

        
        for (int i = 0; i < p.length(); i++) {
            char ch = p.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int l = 0;
        int cnt = 0;

        int minLen = Integer.MAX_VALUE;
        int start = 0;

        
        for (int r = 0; r < s.length(); r++) {

            char ch = s.charAt(r);

            if (map.containsKey(ch)) {

                if (map.get(ch) > 0) {
                    cnt++;
                }

                map.put(ch, map.get(ch) - 1);
            }

            
            while (cnt == p.length()) {

           
                if (r - l + 1 < minLen) {
                    minLen = r - l + 1;
                    start = l;
                }

                char left = s.charAt(l);

                if (map.containsKey(left)) {

                    map.put(left, map.get(left) + 1);

                    if (map.get(left) > 0) {
                        cnt--;
                    }
                }

                l++;
            }
        }

       
        if (minLen == Integer.MAX_VALUE) {
            return "";
        }

        return s.substring(start, start + minLen);
    }
}