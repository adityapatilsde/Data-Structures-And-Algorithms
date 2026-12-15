package Stack.basics;

import java.util.Stack;

public class StackFramework {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        System.out.println("Size is: "+st.size());
        System.out.println(st);
        st.push(1);
        st.push(23);
        st.push(90);
        st.push(5);
        st.push(34);

        System.out.println(st.peek());
        System.out.println(st);
        st.pop();
        System.out.println(st);
        System.out.println("Size is: "+st.size());
    }
}
