class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> ans = new HashSet<>();
        for(int i=0 ; i<bulbs.size() ; i++)
        {
            if(ans.contains(bulbs.get(i)))
            {
                ans.remove(bulbs.get(i));
            }
            else{
                ans.add(bulbs.get(i));
            }
        }
       List<Integer> result = new ArrayList<>(ans);
       Collections.sort(result);
       return result;
    }
}