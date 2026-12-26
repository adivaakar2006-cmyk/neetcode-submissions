class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int [] a=new int [m+n];
        int i=0;
        int j=0;
        int k=0;
        while(i<=m-1&&j<=n-1){
            if(nums1[i]<=nums2[j]){
                a[k++]=nums1[i];
                i++;
            }
            else if(nums1[i]>nums2[j]){
                a[k++]=nums2[j];
                j++;
            }
        }
        while(i<=m-1){
            a[k++]=nums1[i];
            i++;
        }
        while(j<=n-1){
            a[k++]=nums2[j];
            j++;
        }
        for(int x=0;x<k;x++){
            nums1[x]=a[x];
        }
    }
}