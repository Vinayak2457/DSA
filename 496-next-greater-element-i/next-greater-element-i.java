class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer,Integer> map=new HashMap<>();
        Stack<Integer> stack=new Stack<>();
        for(int num:nums2){
            while(!stack.isEmpty() && stack.peek()<num){
                map.put(stack.pop(),num);

            }
            stack.push(num);
        }
        int [] ans=new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            ans[i] = map.getOrDefault(nums1[i], -1);
        }
        //O(n*n)
        // int [] ans=new int [nums1.length];
        // int k=0;
        // for(int i=0;i<nums1.length;i++){
        //     for(int j=0;j<nums2.length;j++){
        //         if(nums1[i]==nums2[j]){
        //             int x=-1;
        //             for(int p=j+1;p<nums2.length;p++){
        //                 if(nums1[i]<nums2[p]){
        //                     x=nums2[p];
        //                     break;
        //                 }
        //             }
        //             ans[k++]=x;
        //         }
        //     }
        // }
        return ans;
    }
}