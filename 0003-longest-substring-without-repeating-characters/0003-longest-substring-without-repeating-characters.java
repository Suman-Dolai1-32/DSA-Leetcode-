class Solution {
    public int lengthOfLongestSubstring(String s) {
        int i = 0;
        int maxLen = Integer.MIN_VALUE;
        HashMap<Character,Integer> map = new HashMap<>();
        for(int j = 0;j<s.length();j++)
        {
            map.put(s.charAt(j),map.getOrDefault(s.charAt(j),0)+1);
            while(map.get(s.charAt(j)) > 1)
            {
                map.put(s.charAt(i),map.get(s.charAt(i)) - 1);
                if(map.get(s.charAt(i)) == 0)
                    map.remove(s.charAt(i));
                i++;
            }
            maxLen = Math.max(maxLen,j - i + 1);
        }
        return maxLen == Integer.MIN_VALUE?0:maxLen;
    }
}