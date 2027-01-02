class Solution {
    public int distributeCandies(int[] candyType) {
        HashMap<Integer,Integer>map = new HashMap<>();
        int ans = 1;
        for(int i = 0; i<candyType.length; i++)
        {
            map.put(candyType[i],map.getOrDefault(candyType[i],0)+1);
        }
        int n = candyType.length/2;
        if(map.size()>n)
        {
            ans = n;
        }
        else{
            ans = map.size();
        }
        return ans;
    }
}