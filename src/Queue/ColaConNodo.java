package Queue;

import Node.NodeD;

public class ColaConNodo<E> implements Queue<E> {
	
	protected int cant;
	protected NodeD<E> frente;
	protected NodeD<E> fondo;
	
	public ColaConNodo() {
		cant=0;
		frente= new NodeD<E>(null);
		fondo= new NodeD<E>(null);
		frente.setNext(fondo);
		fondo.setPrev(frente);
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
	public E front() throws EmptyQueueException {
		if(cant==0) {
			throw new EmptyQueueException("La cola está vacía");
		}
		return frente.getNext().element();
	}
	@Override
	public void enqueue(E element) {
		NodeD<E> nodo = new NodeD<E>(element);
		nodo.setNext(fondo);
		nodo.setPrev(fondo.getPrev());
		fondo.getPrev().setNext(nodo);
		fondo.setPrev(nodo);
		cant++;
	}

	@Override
	public E dequeue() throws EmptyQueueException {
		if(cant==0) {
			throw new EmptyQueueException("La cola está vacía");
		}
		NodeD<E> nodo = frente.getNext();
		E retorno = nodo.element();
		frente.setNext(nodo.getNext());
		nodo.getNext().setPrev(frente);
		nodo.setNext(null);
		nodo.setPrev(null);
		cant--;
		return retorno;
	}
}
