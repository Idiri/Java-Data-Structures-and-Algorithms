package Stacks;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {


        // stack = LIFO data structure. Last-In First-Out
        //         stores objects into a sort of vertical tower
        //         push() to add to the top
        //         pop() to remove from the top


            Stack<String> stack = new Stack<String>();

            stack.push("Minecraft");
            stack.push("Skyrim");
            stack.push("Borderlands");
            stack.push("FFVII");

            //String myFavGame = stack.pop();
            //System.out.println(stack.peek());
            //System.out.println(stack.search("Fallout76"))
            //System.out.println(stack);

            //use of stacks?
            // 1. undo/redo features in text editors
            // 2. moving back/forward through browser history
            // 3. backtracking algorithms (maze, file directories)
            // 4. calling functions (call stack)






    }
}
