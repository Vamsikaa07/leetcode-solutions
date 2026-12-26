class Solution {
    public static boolean isPoss(int[] weights,int mid,int d){
        int sum=0;
        int days = 1;
        for(int i :weights){
            
            if(sum+i<=mid){
                sum+=i;
            }else{
                days++;
                sum=i;
            }
        }
        if(days<=d)return true;
        return false;
    }
    public int shipWithinDays(int[] weights, int d) {
        int low = 0;
        int high = 0;
        for(int i:weights){
            low = Math.max(low,i);
            high+=i;
        }
        int ans = Integer.MAX_VALUE;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(isPoss(weights,mid,d)){
                ans = Math.min(ans,mid);
                high = mid-1;
            }else{
                low = mid+1;
            }

        }
        return ans;
    }
}