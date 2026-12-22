class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        // code here
        int[] ans = new int[n];
        for(int i=0; i < intervals.length; i++)
        {
            int l = intervals[i][0];
            int r = intervals[i][1];
            int count = intervals[i][2];
        
            ans[l] += count;
            if((r+1) < n)
                ans[r+1] -= count;
        }
        for(int j=1; j<n; j++)
        {
            ans[j] = ans[j-1] + ans[j];
        }
        return ans;
    }
}