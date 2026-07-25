package Binary_Search;
class LC_852 {
    public int peakIndexInMountainArray(int[] arr) {
        int n=arr.length;
        int l=0;
        int r=n-1;

        while(l<=r) {
            int mid=l + (r-l)/2;
            if((mid==0 || arr[mid]>arr[mid-1]) && (mid==n-1 || arr[mid]>arr[mid+1])) {
                return mid;
            } else if(mid==0 || arr[mid]>arr[mid-1]) {
                l=mid+1;
            } else {
                r=mid-1;
            }
        }
        return -1;
    }
}
