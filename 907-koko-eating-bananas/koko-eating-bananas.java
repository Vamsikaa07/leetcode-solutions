class Solution {
    public static boolean isPoss(int[] piles,int mid,int h){
        int res = 0;
        for(int i:piles){
            res+=Math.ceil((double)i/mid);
        }
        if(res<=h)return true;
        else
        return false;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;int high = 0;
        for(int i:piles){
            high = Math.max(high,i);
        }
        int ans = high;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(isPoss(piles,mid,h)){
                ans = Math.min(ans,mid);
                high = mid-1;
            }else{
                low = mid+1;
            }
        }
        return ans;
    }
}