import java.util.Stack;

class Solution {
    public int minAddToMakeValid(String s) {
        Stack<Integer> stack = new Stack<>();
        int ans = 0;

        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                stack.push(1);
            } else if (ch == ')') {
                if (stack.isEmpty()) {
                    ans++;
                } else {
                    stack.pop();
                }
            }
        }

        return ans + stack.size();
    }
}