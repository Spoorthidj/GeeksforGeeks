class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
        // code here
        //Store minimum ending elements
        ArrayList<Integer> tails = new ArrayList<>();
        //Traverse the array
        for(int num : arr)
        {
            //Binary search for first element > x
            int left = 0;
            int right = tails.size();
            while(left < right)
            {
                int mid = left + (right-left)/2;
                if(tails.get(mid) > num)
                    right = mid;
                else
                    left = mid+1;
            }
            //Insert or replace
            if(left == tails.size())
                tails.add(num);
            else
                tails.set(left, num);
        }
        //return Length of tails
        return tails.size();
    }
}