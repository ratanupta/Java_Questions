package Stack;

public class DequeUsingArray {
    private int[] dequeue;
    private int front;
    private int rear;
    private int size; //
    private int capacity; // means dequeue ki max capacity 5 hai
    public DequeUsingArray(int capacity) {
       this.capacity = capacity;
        this.dequeue = new int[capacity];
        this.front = -1;
        this.rear = -1;
        this.size = 0;
    }

    public void insertAtRear(int data) {
        if(size == capacity){
            System.out.println("Deque is full");
            return;
        }
        if(front == -1){
            front = 0;
            rear = 0;
        }
        else{
            rear = (rear +1) % capacity;
        }
        dequeue[rear] = data;
        size++;
    }


    public void insertAtFront(int data) {
        if(size == capacity){
            System.out.println("Deque is full");
            return;
        }
        if(front == -1){
            front = 0;
            rear = 0;
        }
        else{
            front = (front -1 + capacity) % capacity;
        }
        dequeue[front] = data;
        size++;
    }

    void display(){
        if(size == 0){
            System.out.println("Deque is empty");
        }
        int index = front ;
        for(int i = 0 ; i < size ; i++){
            System.out.print(dequeue[index] + " ");
            index = (index + 1) % capacity;
        }
        System.out.println();
    }
    public static void main(String[] args) {

        DequeUsingArray deque = new DequeUsingArray(5);
        deque.insertAtFront(78);
        deque.insertAtFront(20);
        deque.insertAtRear(90);
        deque.insertAtRear(10);


        for (int i = 0 ; i <= deque.size ; i++){
            System.out.print(deque.dequeue[i] + " ");
        }
        System.out.println();
        deque.display();
    }
}
