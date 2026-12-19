import org.w3c.dom.Node;

public class CircularNode {

    int data;
    CircularNode next;

    public CircularNode(int data){
        this.data = data;
        this.next = null;
    }
}
