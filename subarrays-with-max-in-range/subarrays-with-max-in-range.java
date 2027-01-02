class Solution {
    public int countSubarrays(int[] arr, int l, int r) {
        // code here
        return(int)(countAtMost(arr,r)-countAtMost(arr,l-1));
    }
    private long countAtMost(int[] arr, int limit){
        long total=0;
        long length=0;
        for(int x:arr){
            if(x<=limit){
                length++;
                total+=length;
            }else{
                length=0;
            }
        }
        return total;
    }
}