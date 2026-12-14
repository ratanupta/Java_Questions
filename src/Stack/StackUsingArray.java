package Stack;

public class StackUsingArray {
    private int[] array;
    private int top;
    private int capacity;

    //initilize constructor
    public StackUsingArray(int capacity) {
        array = new int[capacity];
        top = -1;
        this.capacity = capacity;
    }

    //insert element in the array
    public void push(int value) {
        if(top == capacity - 1){
            System.out.println("Stack OverFlow");
            return;
        }
        top++;
        array[top] = value;
    }

    //remove elemet from the top
    public int pop() {
        if(top == -1){
            System.out.println("Stack Underflow");
            return -1;
        }

        int removedElement = array[top];
        top--;
        return removedElement;
    }

    // find the top element from the array
    public int peak() {
        if(top == -1){
            System.out.println("Stack is empty");
            return -1;
        }
        return array[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }
    public boolean isFull() {
        return top == capacity-1;
    }

    public int size() {
        return top+1;
    }
    public boolean display() {
        if(top == -1){
            System.out.println("Stack is empty");
            return false;
        }
        for(int i = top ; i >= 0 ; i--){
            System.out.print(array[i] + " ");
        }
        return false;
    }

    public static void main(String[] args){
        StackUsingArray stackUsingArray = new StackUsingArray(5);
        stackUsingArray.peak();
        stackUsingArray.push(1);
        stackUsingArray.push(2);
        stackUsingArray.push(3);
        System.out.println(stackUsingArray.size());
        stackUsingArray.push(4);
        stackUsingArray.push(5);
        System.out.println(stackUsingArray.display());
        stackUsingArray.pop();
        System.out.println(stackUsingArray.display());
        stackUsingArray.pop();
        System.out.println(stackUsingArray.display());
        stackUsingArray.pop();
        System.out.println(stackUsingArray.display());


        System.out.println(stackUsingArray.peak());l
    }
}
