package Stack;

public class StackImpleUSingLinkedList {
    private Node top ;
    private  int size;
    public StackImpleUSingLinkedList() {
        this.top = null;
        this.size = 0;
    }

   public  void push(int data){
        Node newNode = new Node(data);
        if(this.top == null){
            System.out.println("Stack underflow");
        }
        newNode.next = this.top;
        this.top = newNode;
        size++;
   }

   public  int pop(){
        if(this.top == null){
            System.out.println("Stack underflow");
            return -1;
        }
        int removedItem = this.top.data;
        this.top = top.next;
        size--;
        return removedItem;

   }

   public int peak(){
        if(this.top == null){
            System.out.println("Stack underflow");
        }
        return this.top.data;
   }

   public boolean isEmpty(){
        if(this.top == null){
            System.out.println("Stack underflow");
            return true;
        }
        return false;
   }

   public int size(){
        return this.size;
   }

    public void display(){
        if(isEmpty()){
            System.out.println("Stack is empty");
            return;
        }

        Node current = this.top;
        while(current != null){
            System.out.print(current.data + " ");
            current = current.next;
        }
    }

    public static void main(String[] args) {

        StackImpleUSingLinkedList stack = new StackImpleUSingLinkedList();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        stack.push(60);
        stack.push(70);
        System.out.println("Stack elements:");
        stack.display();

        System.out.println("Stack size: " + stack.size());

        System.out.println("Top element: " + stack.peak());

        System.out.println("Removed element: " + stack.pop());

        System.out.println("After pop:");
        stack.display();

        System.out.println("Stack size: " + stack.size());

        System.out.println("Is stack empty? " + stack.isEmpty());
        stack.display();
        stack.pop();
        System.out.println("After pop:");
        stack.display();

    }
}
