class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length())
        {
            return false;
        }
        int []man=new int [26];
        for(int i=0;i<s.length();i++)
        {
            man[s.charAt(i)-'a']++;
            man[t.charAt(i)-'a']--;
        }
        for(int fine:man)
        {
            if(fine!=0)
            {
                return false;
            }
        }
        return true;

    }
}
