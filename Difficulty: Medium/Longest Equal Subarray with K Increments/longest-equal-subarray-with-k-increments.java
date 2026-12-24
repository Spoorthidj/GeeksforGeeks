class Solution {
    public int longestEqualK(int[] arr, int k) {
        // code here
        int n = arr.length;
        int left = 0;
        int ans = 0;
        long currSum = 0;
        Deque<Integer> dq = new ArrayDeque<>();
        for(int right=0; right<n; right++)
        {
            currSum += arr[right];
            while(!dq.isEmpty() && arr[dq.peekLast()] <= arr[right])
            {
                dq.pollLast();
            }
            dq.offerLast(right);
            while(true)
            {
                long operationCount = (long)arr[dq.peekFirst()] * (right-left+1) - currSum;
                if(operationCount <= k)
                    break;
                currSum -= arr[left];
                if(dq.peekFirst() == left)
                {
                    dq.pollFirst();
                }
                left++;
            }
            ans = Math.max(ans, right-left+1);
        }
        return ans;
    }
}