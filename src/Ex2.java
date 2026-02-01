public class Ex2 {
    public static boolean isBalanced(String exp) {
        SingleArrayStack stack = new SingleArrayStack(exp.length());

        for (int i = 0; i < exp.length(); i++) {
            char ch = exp.charAt(i);

            if (ch == '{' || ch == '(' || ch == '[') {
                stack.push(ch);
            }

            else if (ch == '}' || ch == ')' || ch == ']') {

                if (stack.isEmpty()) {
                    return false;
                }

                char last = stack.pop();
                if (!isMatchingPair(last, ch)) {
                    return false;
                }
            }
        }
        //This to guard for remaining
        return stack.isEmpty();
    }

    private static boolean isMatchingPair(char open, char close) {
        return (open == '(' && close == ')') ||
                (open == '{' && close == '}') ||
                (open == '[' && close == ']');
    }

    public static void main(String[] args) {
        System.out.println(isBalanced("cdsa (){}"));
    }
}
