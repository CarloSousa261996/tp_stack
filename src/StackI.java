public interface StackI <T>{

    void push(T o) throws FullStackException;
    T pop() throws EmptyStackException;
    T peek() throws EmptyStackException;
    int size();
    boolean isEmpty();
    void clear();
}
