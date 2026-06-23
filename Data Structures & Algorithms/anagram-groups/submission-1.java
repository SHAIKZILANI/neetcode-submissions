class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map=new HashMap<>();
        for(String s:strs)
        {
            int a[]=new int[26];
            for(char c:s.toCharArray())
            {
                a[c-'a']++;
            }
            String fine=Arrays.toString(a);
         
            map.putIfAbsent(fine,new ArrayList<>());
            map.get(fine).add(s);
        }
        return new ArrayList<>(map.values());
    }
}
