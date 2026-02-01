import java.sql.Array;
import java.util.Arrays;
import java.util.Stack;

public class Rotate {
    public static <T> void rotate(T[] arr,int d,int n){
        if (n == 0 || d == 0) {
            System.out.println("Array size is 0 or d is 0, can't rotate");
            return;
        }

        int simplifiedRotation = d % n;
        if (simplifiedRotation == 0){
            System.out.println("Simplified Rotation");
            return;
        }

        Stack<T> leftStack = new Stack<>();

        for (int i = d-1; i >= 0; i--){
            leftStack.push(arr[i]);
        }

        for (int i = d; i < n; i++) {
            arr[i-d] = arr[i];
        }

        for (int i = n-1; i >= n-d; i--) {
            arr[i] = leftStack.pop();
        }

//        System.out.println(Arrays.toString(arr));


    }
    public static void main(String[] args) {
        Integer[] myArr = {1,2,3,4,5};
        rotate(myArr,2, myArr.length);
    }
}
