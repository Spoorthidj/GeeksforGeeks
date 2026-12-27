class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        // code here
        int maxlen = 2*(r-l)+1;
        //check wheather sequence posiible
        if(n > maxlen)
            return new int[]{-1};
        //ans arr to store sequence
        int ans[] = new int[n];
        //Find number of elements on left side
        int left = Math.max(2,n-(r-l));
        //start is value placed at index 0
        int start = r-left+1;
        //fill left side i.e increasing part
        for(int i=0; i<left; i++)
        {
            ans[i] = start+i;
        }
        //fill right side i.e decreasing part
        for(int i=left; i<n;i++)
        {
            ans[i] = r-(i-left+1);
        }
        //return ans arr
        return ans;
    }
}