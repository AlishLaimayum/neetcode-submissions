class Solution {
    public void sortColors(int[] nums) {
        int ic=0,iw=0,ib=0;
        for(int num:nums){
            if(num==0) ic+=1;
            if(num==1) iw+=1;
        }
        ib=ic+iw;
        iw=ic;
        for(int i=0;i<nums.length;i++){
            if(i<iw) nums[i]=0;
            else if(i<ib) nums[i]=1;
            else nums[i]=2;
        }
    }
}