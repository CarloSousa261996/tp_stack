import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class StackTest  {

    @org.junit.jupiter.api.BeforeEach
    void setUp() {
        Stack stack = new Stack<>(7);
    }

    @org.junit.jupiter.api.Test
    void push() {
        Stack stack = new Stack(7);
        stack.push("Carlos");
        stack.push("Albano");
        stack.push("Eduardo");
        stack.push("carol");
        stack.push("Alberto");
        stack.push("Fabio");
        stack.push("Joao");
        //stack.push("test");
        //stack.push("Tiago");
        assertEquals("Fabio", stack.pop());
    }

    @org.junit.jupiter.api.Test
    void pop() {
        Stack stack = new Stack(7);
        stack.push("Carlos");
        stack.push("Albano");
        stack.push("Eduardo");
        stack.push("carol");
        stack.push("Alberto");

        assertEquals("carol", stack.pop());
    }

    @org.junit.jupiter.api.Test
    void peek() {
        Stack stack = new Stack(7);
        stack.push("Carlos");
        stack.push("Albano");
        stack.push("Eduardo");
        stack.push("carol");

        assertEquals("carol", stack.peek());
    }

    @org.junit.jupiter.api.Test
    void size() {
        Stack stack = new Stack(7);

        stack.push("Carlos");
        stack.push("Albano");
        stack.push("Eduardo");
        /*stack.push("carol");
        stack.push("Alberto");
        stack.push("Fabio");
        stack.push("Joao");
        stack.push("Carlos");*/


        assertEquals(3, stack.size());
    }

    @org.junit.jupiter.api.Test
    void isEmpty() {
        Stack stack = new Stack(7);
        /*stack.push("Carlos");
        stack.push("Albano");
        stack.push("Eduardo");
        stack.push("carol");*/

        assertTrue(stack.isEmpty());
    }

    @org.junit.jupiter.api.Test
    void clear() {
        Stack stack = new Stack(7);
        stack .push("Carlos");
        stack.pop();
        stack.push("Albano");
        stack.push("Eduardo");
        stack.push("carol");
        stack.clear();

        assertTrue(stack.isEmpty());
    }
}