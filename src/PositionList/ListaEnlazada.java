package PositionList;

import Position.Position;

import java.util.Iterator;

import Node.Node;


public class ListaEnlazada<E> implements PositionList<E>{
	
	protected int cant;
	protected Node<E> header;
	protected Node<E> trailer;
	
	public ListaEnlazada() {
		cant=0;
		header= new Node<E>(null);
		trailer = new Node<E>(null);
		header.setNext(trailer);
	}

	private Node<E> checkPosition(Position<E> p) throws InvalidPositionException {
		if(isEmpty() || p == null || p==header || p==trailer) {
			throw new InvalidPositionException("La posición no es válida");
		}
		return (Node<E>) p;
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
		if(this.isEmpty()) {
			throw new EmptyListException("La lista está vacía");
		}
		return header.getNext();
	}

	@Override
	public Position<E> last() throws EmptyListException {
		if(this.isEmpty()) {
			throw new EmptyListException("La lista está vacía");
		}
		Node<E> actual= header.getNext();
		while (actual.getNext()!=trailer) {
			actual= actual.getNext();
		}
		return actual;
	}

	@Override
	public Position<E> next(Position<E> p) throws InvalidPositionException, BoundaryViolationException {
		Node<E>nodo =checkPosition(p);
		if (nodo.getNext()==trailer) {
			throw new BoundaryViolationException("Fuera de rango");
		}
		return nodo.getNext();
	}

	@Override
	public Position<E> prev(Position<E> p) throws InvalidPositionException, BoundaryViolationException {
		Node<E>nodo =checkPosition(p);
		if (header.getNext()==nodo) {
			throw new BoundaryViolationException("Fuera de rango");
		}
		Node<E> actual= header.getNext();
		while(actual.getNext()!=nodo) {
			actual=actual.getNext();
		}
		return actual;
	}

	@Override
	public void addFirst(E element) {
		Node<E> nodo = new Node<E>(element);
		nodo.setNext(header.getNext());
		header.setNext(nodo);
		cant++;
	}

	@Override
	public void addLast(E element) {
		Node<E> nodo = new Node<E>(element);
		nodo.setNext(trailer);
		Node<E> actual= header;
		while (actual.getNext()!=trailer) {
			actual= actual.getNext();
		}
		actual.setNext(nodo);
		cant++;
	}

	@Override
	public void addAfter(Position<E> p, E element) throws InvalidPositionException {
		Node<E>nodo =checkPosition(p);
		Node<E>nuevo = new Node<E>(element);
		nuevo.setNext(nodo.getNext());
		nodo.setNext(nuevo);
		cant++;
	}

	@Override
	public void addBefore(Position<E> p, E element) throws InvalidPositionException {
		Node<E>nodo =checkPosition(p);
		Node<E>nuevo = new Node<E>(element);
		Node<E> actual= header;
		while (actual.getNext()!=nodo) {
			actual= actual.getNext();
		}
		nuevo.setNext(nodo);
		actual.setNext(nuevo);
		cant++;
	}

	@Override
	public E remove(Position<E> p) throws InvalidPositionException {
		Node<E>nodo =checkPosition(p);
		Node<E> actual= header;
		while (actual.getNext()!=nodo) {
			actual= actual.getNext();
		}
		actual.setNext(nodo.getNext());
		cant--;
		return nodo.element();
	}

	@Override
	public E set(Position<E> p, E element) throws InvalidPositionException {
		Node<E>nodo =checkPosition(p);
		E retorno = nodo.element();
		nodo.setElement(element);
		return retorno;
	}

	@Override
	public Iterator<E> iterator() {
		return new IteradorListaSimple<E>(this);
	}

	@Override
	public Iterable<Position<E>> positions() {
		ListaEnlazada<Position<E>> retorno = new ListaEnlazada<>();
		Node<E> actual = header.getNext();
		while (actual != trailer) {
			retorno.addLast(actual);
			actual = actual.getNext();
		}
		return retorno;
	}
}
