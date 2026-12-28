package Stack;

public class StackImpleUSingLinkedList {
    private Node top ;
    private  int size;
    public StackImpleUSingLinkedList() {
        this.top = null;
        this.size = 0;
    }

    public void push(int data) {
        Node newNode = new Node(data); // ek node bnaya jise hum add karege
        newNode.next = top; // top ko hum newNode ka next bana dege
        top = newNode; // new node ko hum top mai dal dege
        size++; // size ko bada dege
    }

   public  int pop(){
        if(this.top == null){
            System.out.println("Stack underflow");
            return -1;
        }
        int removeValue = top.data;
        this.top = top.next;
        size--;
        return removeValue;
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
        stack.display();
        System.out.println("Top element: " + stack.peak());
        stack.display();
        stack.display();
        stack.pop();
        stack.display();
    }
}
