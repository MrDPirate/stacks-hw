import java.util.Stack;

public class Reverse {
    public static void reverse(Stack <Integer> stack) {
        if (stack.empty()){
            System.out.println("stack is empty");
            return;
        }

        Stack<Integer> tmpStack0 = new Stack<>();
        Stack<Integer> tmpStack1 = new Stack<>();

        while (!stack.empty()){
            tmpStack0.push(stack.pop());
        }

        while (!tmpStack0.empty()){
            tmpStack1.push(tmpStack0.pop());
        }

        while (!tmpStack1.empty()){
            stack.push(tmpStack1.pop());
        }
        System.out.println(stack.toString());
    }

    public static void main(String[] args) {
        Stack<Integer> myStack = new Stack<>();
        for (int i = 1; i <= 5; i++){
            myStack.push(i);
        }
        System.out.println(myStack.toString());
        reverse(myStack);
    }
}
