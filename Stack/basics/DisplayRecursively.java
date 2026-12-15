package Stack.basics;
import java.util.Stack;
public class DisplayRecursively {
    public static void DisplayRecursion(Stack<Integer> st){
        if(st.size() == 0) return;
        int top = st.pop();
        DisplayRecursion(st);
        System.out.print(top+" ");
        st.push(top);
    }
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        st.push(6);
        st.push(7);
        st.push(8);
        st.push(9);
        DisplayRecursion(st);
    }
}
