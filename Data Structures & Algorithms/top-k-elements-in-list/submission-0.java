class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int num:nums){
            map.put(num, map.getOrDefault(num,0)+1);
        }
        ArrayList<Integer> list = new ArrayList<>();
        for(int key:map.keySet()){
            list.add(key);
        }
        Collections.sort(list,(a,b)->map.get(a)-map.get(b));

        int ans[]=new int[k];
        int index=0;
        for(int i=list.size()-k;i<list.size();i++){
                   ans[index]=list.get(i);
                   index++;
        }
    return ans;
        
    }
}
