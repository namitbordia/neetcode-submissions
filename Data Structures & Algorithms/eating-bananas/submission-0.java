class Solution {
    private long helper(int[] piles , int k ,int h){
        long time =0;
        for(int i =0;i<piles.length;i++){
            time +=(piles[i]+(long)k-1)/k;
            if(time>h){
                return time;
            }
        }
        return time;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high= 0;
        for(int i =0;i<piles.length;i++){
            high = Math.max(high,piles[i]);
        }
        int ans = high ;
        while(low<=high){
            int mid = low+(high-low)/2;
            long c = helper(piles , mid, h);
            if(c<= h){
                ans = mid;
                high = mid-1;
            }
            
            else{
                low = mid+1;
            }
        }
        return ans;
    }
}