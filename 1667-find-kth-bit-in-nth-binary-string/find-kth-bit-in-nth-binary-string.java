class Solution {
    public char findKthBit(int n, int k) {
        StringBuilder sb=new StringBuilder("0");
        for(int i = 2; i <= n; i++) {
            StringBuilder temp = reverse(invert(sb.toString()));
           sb.append("1");
             sb.append(temp);
      }  
        return sb.charAt(k-1);
    }
    public StringBuilder reverse(StringBuilder sb){
          StringBuilder s=new StringBuilder();
          for(int i=sb.length()-1;i>=0;i--){
             s.append(sb.charAt(i));
          }
          return s;
    }
    public StringBuilder invert(String sb){
        StringBuilder s=new StringBuilder();
        for(char i:sb.toCharArray()){
            if(i=='1') s.append("0");
            else s.append("1");
        }
        return s;
    }

}