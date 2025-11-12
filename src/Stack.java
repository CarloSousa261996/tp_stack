public class Stack <T> implements StackI <T> {

    private T[] array;
    private int capacity;
    private int size;

    public Stack(int capacity) {
        array = (T[]) new Object[capacity];
        this.capacity = capacity;
        this.size = 0;
    }


    @Override
    public void push(T o) throws FullStackException  {

        if (size == capacity) {
            throw new FullStackException();
        }
         this.array[size] = o;
         this.size++;
    }

    @Override
    public T pop()  throws EmptyStackException {
        if (size == 0) {
            throw new EmptyStackException();
        }
        this.array[--this.size] = null;
        return this.array[size - 1];

    }

    @Override
    public T peek() throws EmptyStackException {
        if (size == 0) {
            throw new EmptyStackException();
        }
        return this.array[this.size - 1];
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public void clear() {
        for(int i = 0; i < capacity; i++){
            array[i] = null;
        }
        this.size = 0;

    }
}
