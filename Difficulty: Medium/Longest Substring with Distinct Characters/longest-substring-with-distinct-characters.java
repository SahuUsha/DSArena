
class Solution {
    public int longestUniqueSubstr(String s) {

        HashMap<Character, Integer> map = new HashMap<>();

        int maxLen = 0;
        int start = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            map.put(ch, map.getOrDefault(ch, 0) + 1);

            while (map.get(ch) > 1) {

                char cr = s.charAt(start);

                map.put(cr, map.get(cr) - 1);

                if (map.get(cr) == 0) {
                    map.remove(cr);
                }

                start++;
            }

            maxLen = Math.max(maxLen, i - start + 1);
        }

        return maxLen;
    }
}
