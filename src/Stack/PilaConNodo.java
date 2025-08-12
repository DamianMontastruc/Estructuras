package Stack;

import Node.NodeD;

public class PilaConNodo<E> implements Stack<E> {
	
	protected int cant;
	protected NodeD<E> tope;
	
	public PilaConNodo() {
		cant = 0;
		tope =  new NodeD<E>(null);
	}
		
	@Override
	public int size() {
		return cant;
	}

	@Override
	public boolean isEmpty() {
		return cant==0;
	}

	@Override
	public E top() throws EmptyStackException {
		if(cant==0) {
			throw new EmptyStackException("La pila está vacía");
		}
		return tope.getNext().element();
	}

	@Override
	public void push(E element) {
		NodeD<E> nodo = new NodeD<E>(element);
		nodo.setPrev(tope);
		if(cant==0) {
			nodo.setPrev(tope);
			tope.setNext(nodo);
			cant++;
		}
		else {
			nodo.setNext(tope.getNext());
			tope.getNext().setPrev(nodo);
			tope.setNext(nodo);
			cant++;
		}
	}

	@Override
	public E pop() throws EmptyStackException {
		if(cant==0) {
			throw new EmptyStackException("La pila está vacía");
		}
		NodeD<E> nodo = tope.getNext();
		E retorno = nodo.element();
		if(cant!=1) {
			tope.setNext(nodo.getNext());
			nodo.getNext().setPrev(tope);
		}
		else {
			tope.setNext(null);
		}
		nodo.setNext(null);
		nodo.setPrev(null);
		cant--;
		return retorno;
	}
}