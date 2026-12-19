package ArrayImplementation;

public class ArrayStack {

    private int size; // maximum size of the array;
    private int top; // indexes of the elements;
    private int[] stackArray;

    public ArrayStack(int size){
        this.size = size;
        this.top = -1;
        this.stackArray = new int[size];
    }

    public boolean isEmpty(){
        if(top == -1){
            return true;
        }else{
            return false;
        }
    }

    public void push(int element){
        if(top == size-1){
            System.out.println("Stack is Overflow");
        }else{
            stackArray[++top] = element;
        }
    }

    public int pop(){
        if(top == -1){
            System.out.println("Stack is Underflow");
            return -1;
        }else{
            return stackArray[top--];
        }
    }

    public int peek(){
        if(top == -1){
            System.out.println("Stack is Underflow");
            return -1;
        }else{
            return stackArray[top];
        }
    }

    public void printStackArray(){
        if(top == -1){
            System.out.println("Stack is empty");
        }else{
            for(int i=0; i<=top; i++){
                System.out.print(stackArray[i] + " ");
            }
            System.out.println();
        }
    }

}
