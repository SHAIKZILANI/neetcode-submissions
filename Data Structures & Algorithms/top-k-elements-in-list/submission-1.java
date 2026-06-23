
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> m = new HashMap<>();

        for (int a : nums) {
            m.put(a, m.getOrDefault(a, 0) + 1);
        }

        ArrayList<int[]> list = new ArrayList<>();

       for(Map.Entry<Integer,Integer>h:m.entrySet())
       {
        list.add(new int[]{h.getValue(),h.getKey()});
       }
       list.sort((x,y)->y[0]-x[0]);
       int a[]=new int[k];
       for(int i=0;i<k;i++)
       {
        a[i]=list.get(i)[1];
       }
       return a;
    }
}