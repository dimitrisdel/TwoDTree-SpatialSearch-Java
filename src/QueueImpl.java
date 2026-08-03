/*
DELIS DIMITRIOS  p3210043
DELI ELENI       p3200037
*/


import java.util.NoSuchElementException; 
@SuppressWarnings("unchecked")

public class QueueImpl<T> implements Queue<T> {
	
	private Node<T> head = null;
    private Node<T> tail = null;
	Node<T> head1;
	T removed;
	
	public boolean isEmpty(){
		return head == null;
	}
	
	public void put(T item) {
		Node<T> n = new Node<>(item, null);		//create a new node which contains the T(item) and the next node which will always be null

        if (isEmpty()) {					//if the queue is empty then the pointers "head" and "tail" will show to the same node
            head = n;
            tail = n;
        } else {							//if the queue is not empty then:
            tail.setNext(n);				//the next node of the last node will be the new node
            tail = n;						//the last node will now be the new node that we created
        }
	}
	
	public T get() throws NoSuchElementException {
		
		if (isEmpty()) {
            throw new NoSuchElementException("Error.The queue is empty");
		} else {
			removed = head.getData();		//removed is used to get the content of the node that we remove and then return

			if (head == tail) {				//if there is only one item in the queue then head = tail = null
				head = tail = null;
			} else {						//if there are more than one items in the queue:
				head = head.getNext();		//the pointer "head" shows to the next node of the queue
			}
			
			return removed;
		}
	}
	
	public void printQueue() {
		
		if (isEmpty()) {
			System.out.println("No points belong in this rectangle");
		} else {
			head1 = head;						//head1 is a new pointer in order to print the content of the queue. head can't be used because we will lose the first node of the queue
			
			while (head1 != null){
				System.out.println(head1.getData());
				head1 = head1.getNext();		//head1 then shows to the next node until head1 = null which means we printed all the items of the queue
			}
		}
	}
	
}