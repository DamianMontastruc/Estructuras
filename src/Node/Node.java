package Node;

import Position.Position;

public class Node<E> implements Position<E>{

	protected E element;
	protected Node<E> next;
	
	public Node(E elem) {
		element=elem;
		next=null;
	}
	
	public void setNext(Node<E> e) {
		next=e;
	}
	
	public Node<E> getNext(){
		return next;
	}
	
	public void setElement(E elem) {
		element=elem;
	}
	@Override
	public E element() {
		// TODO Auto-generated method stub
		return element;
	}

}
