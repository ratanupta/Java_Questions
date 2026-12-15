package Stack;

public class StackUsingArray {
     private int[] stack;
     private int top;
     private int capacity;
     public StackUsingArray(int size) {
        stack = new int[size];
        top = -1;
        capacity = size;
     }

     public void push(int value) {
         if(top == capacity-1){
             System.out.println("Stack is full");
             return;
         }
         top++;
         stack[top] = value;
     }

     public int pop() {
         if(top == -1){
             System.out.println("Stack is empty");
             return -1;
         }
         return stack[top--];
     }

     public int peek() {
         if(top == -1){
             System.out.println("Stack is empty");
             return -1;
         }
         return stack[top];
     }

     public boolean isEmpty() {
         if(top == -1){
             System.out.println("Stack is empty");
             return true;
         }
         return false;
     }
     public int size() {
         return top+1;
     }

    public void display() {
        if(top == -1){
            System.out.println("Stack is empty");
        }
        for(int i = top ; i >= 0 ; i--){
            System.out.println(stack[i] + " ");
        }

    }

    public static void main(String[] args) {

        StackUsingArray stackUsingArray = new StackUsingArray(5);

        stackUsingArray.peek();

        stackUsingArray.push(1);
        stackUsingArray.push(2);
        stackUsingArray.push(3);

        System.out.println("Size: " + stackUsingArray.size());

        stackUsingArray.push(4);
        stackUsingArray.push(5);

        System.out.println("Initial Stack:");
        stackUsingArray.display();

        stackUsingArray.pop();

        System.out.println("After first pop:");
        stackUsingArray.display();

        stackUsingArray.pop();

        System.out.println("After second pop:");
        stackUsingArray.display();

        stackUsingArray.pop();

        System.out.println("After third pop:");
        stackUsingArray.display();

        System.out.println("Top element: " + stackUsingArray.peek());
    }
}
