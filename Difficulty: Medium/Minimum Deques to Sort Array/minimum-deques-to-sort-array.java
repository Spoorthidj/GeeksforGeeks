class Solution {
    public int minDeques(int[] arr) {
        // code here
        int n = arr.length;
        Integer[] arrindex = new Integer[n];
        for(int i=0; i<n; i++)
        {
            arrindex[i] = i;
        }
        Arrays.sort(arrindex, (a, b) -> Integer.compare(arr[a], arr[b]));
        int peaks = 0;
        for(int i=1; i<n-1; i++)
        {
            if(arrindex[i] > arrindex[i - 1] && arrindex[i] > arrindex[i + 1])
            {
                peaks++;
            }
        }
        return peaks+1;
    }
}