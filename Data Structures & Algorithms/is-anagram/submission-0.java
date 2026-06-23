class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length())
        return false;

        char []sAM=s.toCharArray();
        char []tOM=t.toCharArray();
        Arrays.sort(sAM);
        Arrays.sort(tOM);

        return Arrays.equals(sAM,tOM);

    }
}
