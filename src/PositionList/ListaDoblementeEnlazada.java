package PositionList;

import Node.NodeD;
import Position.Position;

public  class ListaDoblementeEnlazada<E> implements PositionList<E>, Iterable<E> {
	
	protected int cant;
	protected NodeD<E> header;
	protected NodeD<E> trailer;
	
	public ListaDoblementeEnlazada() {
		cant=0;
		header = new NodeD<E>(null);
		trailer = new NodeD<E>(null);
		header.setNext(trailer);
		trailer.setPrev(header);
	}
	
	private NodeD<E> checkPosition(Position<E> p) throws InvalidPositionException {
		if(isEmpty() || p == null || p==header || p==trailer) {
			throw new InvalidPositionException("La posición no es válida");
		}
		return (NodeD<E>) p;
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
	public Position<E> first() throws EmptyListException {
		if(isEmpty()) {
			throw new EmptyListException("La lista está vacía");
		}
		return header.getNext();
	}

	@Override
	public Position<E> last() throws EmptyListException {
		if(isEmpty()) {
			throw new EmptyListException("La lista está vacía");
		}
		return trailer.getPrev();
	}

	@Override
	public Position<E> next(Position<E> p) throws InvalidPositionException, BoundaryViolationException {
		NodeD<E> nodo = checkPosition(p);
		if(nodo==trailer.getPrev()) {
			throw new BoundaryViolationException("Este es el último elemento");
		}
		return nodo.getNext();
	}

	@Override
	public Position<E> prev(Position<E> p) throws InvalidPositionException, BoundaryViolationException {
		NodeD<E> nodo = checkPosition(p);
		if(nodo==header.getNext()) {
			throw new BoundaryViolationException("Este es el primer elemento");
		}
		return nodo.getPrev();
	}

	@Override
	public void addFirst(E element) {
		NodeD<E> nodo = new NodeD<E>(element);
		nodo.setNext(header.getNext());
		nodo.setPrev(header);
		header.getNext().setPrev(nodo);
		header.setNext(nodo);
		cant++;
	}

	@Override
	public void addLast(E element) {
		NodeD<E> nodo = new NodeD<E>(element);
		nodo.setNext(trailer);
		nodo.setPrev(trailer.getPrev());
		trailer.getPrev().setNext(nodo);
		trailer.setPrev(nodo);
		cant++;
	}

	@Override
	public void addAfter(Position<E> p,E element) throws InvalidPositionException {
		NodeD<E> nuevo = new NodeD<E>(element);
		NodeD<E> nodo = checkPosition(p);
		nuevo.setNext(nodo.getNext());
		nuevo.setPrev(nodo);
		nodo.getNext().setPrev(nuevo);
		nodo.setNext(nuevo);
		cant++;
	}

	@Override
	public void addBefore(Position<E> p, E element) throws InvalidPositionException {
		NodeD<E> nuevo = new NodeD<E>(element);
		NodeD<E> nodo = checkPosition(p);
		nuevo.setPrev(nodo.getPrev());
		nuevo.setNext(nodo);
		nodo.getPrev().setNext(nuevo);
		nodo.setPrev(nuevo);
		cant++;
	}

	@Override
	public E remove(Position<E> p) throws InvalidPositionException {
		NodeD<E> nodo = checkPosition(p);
		nodo.getNext().setPrev(nodo.getPrev());
		nodo.getPrev().setNext(nodo.getNext());
		nodo.setNext(null);
		nodo.setPrev(null);
		E elemento = nodo.element();
		cant--;
		return elemento;
	}

	@Override
	public E set(Position<E> p, E element) throws InvalidPositionException {
		NodeD<E> nodo = checkPosition(p);
		E elemento = nodo.element();
		nodo.setElement(element);
		return elemento;
	}

	@Override
	public java.util.Iterator<E> iterator() {
		return new IteradorLista<E>(this);
	}

	@Override
	public Iterable<Position<E>> positions() {
		ListaDoblementeEnlazada<Position<E>> retorno = new ListaDoblementeEnlazada<>();
		NodeD<E> actual = header.getNext();
		while (actual != trailer) {
			retorno.addLast(actual);
			actual = actual.getNext();
		}
		return retorno;
	}
}
