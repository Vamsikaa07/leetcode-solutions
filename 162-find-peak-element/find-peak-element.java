class Solution {
    public int findPeakElement(int[] arr) {
        int n = arr.length;
        if(n==1)return 0;
        if(arr[1]<arr[0])return 0;
        if(arr[n-1]>arr[n-2])return n-1;

        int low = 1;
        int high = n-2;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(arr[mid-1]<arr[mid] && arr[mid+1]<arr[mid])return mid;
            if(arr[mid-1]<arr[mid])low = mid+1;
            else
            high = mid-1;
        }

       return -1; 
    }
}