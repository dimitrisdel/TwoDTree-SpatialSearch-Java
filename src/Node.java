/*
DELIS DIMITRIOS  p3210043
DELI ELENI       p3200037
*/


public class Node<T> {
	
	protected T data;
    protected Node next = null;

    Node(T data, Node next) {
        this.data = data;
		this.next = next;
    }
	
	public T getData() {
        return data;
    }

    public Node getNext() {
        return next;
    }

    public void setNext(Node next) {
        this.next = next;
    }
}