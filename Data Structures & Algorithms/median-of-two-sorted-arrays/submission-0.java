class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        
        int m = nums1.length;
        int n = nums2.length;

        if(m>n){
            return findMedianSortedArrays(nums2, nums1);
        }

        int half = (m+n+1)/2;
        int i = 0;
        int j = m;

        while(i<=j){
            int mid = i+(j-i)/2;
            int k = half -mid;

            int left1 = (mid==0) ? Integer.MIN_VALUE: nums1[mid-1];
            int right1 = (mid==m) ? Integer.MAX_VALUE: nums1[mid];
            int left2 = (k==0) ? Integer.MIN_VALUE: nums2[k-1];
            int right2 = (k==n) ? Integer.MAX_VALUE: nums2[k];
            
            if((left1 <= right2) && (left2 <= right1)){
                int leftMax = Math.max(left1, left2);
                int rightMin = Math.min(right1, right2);

                return (m+n)%2 != 0 ? leftMax : ((double) leftMax + rightMin) / 2.0;
            } else {
                if(left1 > right2){
                    j=mid-1;
                } else {
                    i=mid+1;
                }
            }
        }
        return -1;
    }
}
