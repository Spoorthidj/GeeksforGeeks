class Solution {
    public ArrayList<Integer> largestPermutation(int[] arr) {
        // code here
        //new arraylist to store result arr
        ArrayList<Integer> res = new ArrayList<>();
        //traverse arr
        for(int i=0; i<arr.length; i++)
        {
            //starting res will be empty so add arr[0] to res
            if(res.isEmpty())
            {
                res.add(arr[i]);
            }
            //if current arr large than res add at starting
            else if(arr[i] >= res.get(0))
            {
                res.add(0, arr[i]);
            }
            //if current arr small than res add at ending
            else
            {
                res.add(arr[i]);
            }
        }
        //return the result
        return res;
    }
}