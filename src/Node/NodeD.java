package Node;

import Position.Position;

public class NodeD<E> implements Position<E>{

	protected E element;
	protected NodeD<E> next;
	protected NodeD<E> prev;
	
	public NodeD(E elem) {
		element=elem;
		next=null;
		prev=null;
	}
	
	public void setPrev(NodeD<E> e) {
		prev=e;
	}
	
	public void setNext(NodeD<E> e) {
		next=e;
	}
	
	public NodeD<E> getPrev(){
		return prev;
	}
	
	public NodeD<E> getNext(){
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
