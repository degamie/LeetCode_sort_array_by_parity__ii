class Solution {
  //New Approach 
  //T(C(N) and S(C(N)) ==O(N) as it requires constant Space Alloc iteratively
    public int[] sortArrayByParityII(int[] nums) {//sortArrayByParityII Func Declare
        int n = nums.length;//nums's Array Length Declare
        int  e = 0; // evenPointer Declare
        int o = 1;  // oddPointer Declare
        while (e < n && o < n) {
             while (e < n && nums[e] % 2 == 0) {e += 2;} //iterating Through nums's Even Indx
            ///iterating Through nums's Odd Indx
            while (o < n && nums[o] % 2 == 1) { o += 2;}
            if (e < n && o < n) {//Swapping Nums's Even and Odd Indxes
                int temp = nums[e];
                nums[e] = nums[o];
                nums[o] = temp;
            }
        }
        return nums;//Printing Nums arr
    }
}
    //Old Approach
          // int n=nums.length;
        //  int output;
        // for(int i=0;i<n;i++){
        //    for(int j=i+1;j<n-1;j++){
        //     if(nums[j%2]==1 || nums[i%2]==0){
        //         output=nums[i];
        //         nums[i]=nums[j];
        //         nums[j]=output;
        //     }else output=nums[i];
        // }} return output;


// }
