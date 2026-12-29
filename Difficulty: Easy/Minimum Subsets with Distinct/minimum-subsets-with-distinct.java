class Solution {
    public int minSubsets(int[] arr) {
        // code here
        //minimum no. of subsets required = maximum frequency of any element  
        HashMap<Integer, Integer> map = new HashMap<>();
        int maxFreq = 0;
        //traverse arr
        for(int i=0; i<arr.length; i++)
        {
            //calculate frequency
            map.put(arr[i], map.getOrDefault(arr[i],0)+1);
            //updating maxFreq
            maxFreq = Math.max(maxFreq, map.get(arr[i]));
        }
        return maxFreq;
    }
}