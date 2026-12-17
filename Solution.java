import java.util.Stack;

public class Solution {
       public static int longestValidParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        stack.push(-1); // Base index
        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '(') {
                stack.push(i);
            } else {
                stack.pop();
                if (stack.isEmpty()) {
                            // Naya base index set karein
                    stack.push(i);
                } else {
                          // Valid substring ki length calculate karein
                    maxLength = Math.max(maxLength, i - stack.peek());
                }
            }
        }
          return maxLength;
    }

     public static void main(String[] args) {
        System.out.println(longestValidParentheses("(()"));     // Output: 2
        System.out.println(longestValidParentheses(")()())"));  // Output: 4
        System.out.println(longestValidParentheses(""));        // Output: 0
    }
}
