
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> m = new HashMap<>();

        for (int a : nums) {
            m.put(a, m.getOrDefault(a, 0) + 1);
        }

        PriorityQueue<int[]>p=new PriorityQueue<>((a,b)->a[0]-b[0]);
        for(Map.Entry<Integer,Integer>h:m.entrySet())
        {
            p.offer(new int[]{h.getValue(),h.getKey()});
            if(p.size()>k)
            {
                p.poll();
            }
        }
        int r[]=new int[k];
        for(int i=0;i<k;i++)
        {
            r[i]=p.poll()[1];
        }
        return r;
    }
}