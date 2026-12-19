package LinkedListInplementation;

public class Stack {

    StackNode top;

    public Stack(){
        this.top = null;
    }

    public boolean isEmpty(){
        if(this.top == null){
            return true;
        }else{
            return false;
        }
    }

    public void push(int data){
        StackNode newNode = new StackNode(data);
        if(isEmpty()){
            this.top = newNode;
        }else{
            newNode.next = this.top;
            this.top = newNode;
        }
    }

    public int pop(){
        if(isEmpty()){
            System.out.println("Stack is empty");
            return -1;
        }else{
            int returnElement = top.data;
            top = top.next;
            return returnElement;
        }
    }

    public int peek(){
        if(isEmpty()){
            System.out.println("Stack is empty");
            return -1;
        }else{
            return top.data;
        }
    }

    public void print(){
        if(isEmpty()){
            System.out.println("Stack is empty");
        }else{
            StackNode temp = this.top;
            while(temp != null){
                System.out.print(temp.data + " ");
                temp =temp.next;
            }
            System.out.println();
        }
    }
}
