class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> stack = new Stack<>();
        for ( String operation : operations ) {
            if ( operation.equals("+")) {
                int top = stack.pop();
                int sum = top + stack.peek();
                stack.push(top);
                stack.push(sum);
            }
            else if ( operation.equals("D")) {
                stack.push(stack.peek()*2);
            }
            else if ( operation.equals("C")) {
                stack.pop();
            }
            else {
                stack.push(Integer.parseInt(operation));
            }

        }
        int sum = 0;
        while ( !stack.isEmpty() ) {
            sum += stack.pop();
        }
        return sum;
    }
}