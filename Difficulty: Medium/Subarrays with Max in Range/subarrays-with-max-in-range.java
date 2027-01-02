class Solution {
    public int countSubarrays(int[] arr, int l, int r) {
        // code here
        //Count subarrays whose maximum element <= r
        int count1 = count(arr, r);
        //Count subarrays whose maximum element <= l-1
        int count2 = count(arr, l-1);
        //Subtract invalid subarrays count2 from total allowed subarrays count1
        return count1 - count2;
    }
    //function: Counts subarrays whose max element <= limit
    private int count(int[] arr, int limit)
    {
        // Stores consecutive valid elements ending at current index
        int len = 0;
        // Stores total number of valid subarrays
        int count = 0;
        //traverse arr
        for(int i=0; i<arr.length; i++)
        {
            //if arr value is within limit
            if(arr[i] <= limit)
            {
                // Extend the current valid consecutive segment
                len++;
                //increase count of sub arr
                count += len;
            }
            else
            {
                // Current element is invalid
                // No valid subarray can include this element
                // Reset consecutive valid length
                len = 0;
            }
        }
        //return sub arr count
        return count;
    }
}