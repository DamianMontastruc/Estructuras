package Stack;

import Stack.*;

public class PilaConArreglo<E> implements Stack<E> {
	
	protected int cant;
	protected E tope;
	protected E[] pila;
	
	public PilaConArreglo() {
		cant=0;
		tope=null;
		pila= (E[]) new Object[50];
	}
	
	@Override
	public int size() {
		return cant;
	}

	@Override
	public boolean isEmpty() {
		return tope==null;
	}

	@Override
	public E top() throws EmptyStackException {
		if(this.isEmpty()) {
			throw new EmptyStackException("La pila está vacía");
		}
		return this.tope;
	}
	
	@Override
	public void push(E element) {
		pila[cant]= element;;
		tope=element;
		cant++;
	}

	@Override
	public E pop() throws EmptyStackException {
		if(this.isEmpty()) {
			throw new EmptyStackException("La pila está vacía");
		}
		E aux = tope;
		pila[cant-1]=null;
		cant--;
		if(cant>0) {
			tope=pila[cant-1];
		}
		else {
			tope=null;
		}
		return aux;
	}
}
