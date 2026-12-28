class Solution {
    public int subarrayRanges(int[] arr) {
        // code here
        int n = arr.length;
        
        long maxSum = 0;
        long minSum = 0;
        
        //monotonic stack
        Stack<Integer> st = new Stack<>();
        
        int[] left = new int[n];
        int[] right = new int[n];
        
        //find prev greater
        for(int i=0; i<n; i++)
        {
            while(!st.isEmpty() && arr[st.peek()] <= arr[i])
            {
                st.pop();
            }
            if(st.isEmpty())
                left[i] = -1;
            else
                left[i] = st.peek();
            st.push(i);
        }
        st.clear();
        
        //find next greater
        for(int i=n-1; i>=0; i--)
        {
            while(!st.isEmpty() && arr[st.peek()] < arr[i])
            {
                st.pop();
            }
            if(st.isEmpty())
                right[i] = n;
            else
                right[i] = st.peek();
            st.push(i);
        }
        st.clear();
        
        //find maxSum
        for(int i=0; i<n; i++)
        {
            maxSum += (long)arr[i] * (i-left[i]) * (right[i] - i);
        }
        st.clear();
        
        //find prev smaller
        for(int i=0; i<n; i++)
        {
            while(!st.isEmpty() && arr[st.peek()] >= arr[i])
            {
                st.pop();
            }
            if(st.isEmpty())
                left[i] = -1;
            else
                left[i] = st.peek();
            st.push(i);
        }
        st.clear();
        
        //find next smaller
        for(int i=n-1; i>=0; i--)
        {
            while(!st.isEmpty() && arr[st.peek()] > arr[i])
            {
                st.pop();
            }
            if(st.isEmpty())
                right[i] = n;
            else
                right[i] = st.peek();
            st.push(i);
        }
        st.clear();
        
        //find minSum
        for(int i=0; i<n; i++)
        {
            minSum += (long)arr[i] * (i-left[i]) * (right[i] - i);
        }
        st.clear();
        
        //return max-min
        return (int)(maxSum - minSum);
    }
}