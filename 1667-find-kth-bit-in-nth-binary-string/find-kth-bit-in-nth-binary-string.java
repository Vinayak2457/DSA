class Solution {
    public char findKthBit(int n, int k){
        if(n == 1) return '0';
        int len=(int)(Math.pow(2,n)-1);
        int mid=(int)(len+1)/2;
        if(k==mid) return '1';
        if(k<mid){
            return findKthBit(n-1,k);
        }
        int newK = len-k+1;
        return invert(findKthBit(n-1,newK));
    }
    public char invert(char ch){
        if(ch=='1') return '0';
        return '1';
    }
    
    // public char findKthBit(int n, int k) {
    //     StringBuilder sb=new StringBuilder("0");
    //     check(sb,n);
    //     return sb.charAt(k-1);
    // }
    // public StringBuilder check(StringBuilder sb,int n){
    //     if(n==1) return sb;
    //     StringBuilder temp=reverse(invert(sb.toString()));
    //     sb.append("1");
    //     sb.append(temp);
    //     return check(sb,n-1);
    // }
    // public StringBuilder reverse(StringBuilder sb){
    //       StringBuilder s=new StringBuilder();
    //       for(int i=sb.length()-1;i>=0;i--){
    //          s.append(sb.charAt(i));
    //       }
    //       return s;
    // }
    // public StringBuilder invert(String sb){
    //     StringBuilder s=new StringBuilder();
    //     for(char i:sb.toCharArray()){
    //         if(i=='1') s.append("0");
    //         else s.append("1");
    //     }
    //     return s;
    // }
}