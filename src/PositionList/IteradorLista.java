package PositionList;

import java.util.Iterator;
import java.util.NoSuchElementException;

import Position.Position;

public class IteradorLista<E> implements Iterator<E> {

	protected ListaDoblementeEnlazada<E> lista;
	protected Position<E> cursor;
	
	public IteradorLista(ListaDoblementeEnlazada<E> l){
		try {
			lista=l;
			if(lista.isEmpty()) {
				cursor=null;
			}
			else {
				cursor=lista.first();
			}
		}
		catch(EmptyListException e) {
			e.printStackTrace();
		}
	}
	@Override
	public boolean hasNext() {
		return cursor!=null;
	}

	@Override
	public E next() {
		 if (cursor == null) {
	            throw new NoSuchElementException("No hay más elementos.");
	        }
	        E elemento = cursor.element();
	        try {
	            cursor = lista.next(cursor);
	        } catch (Exception e) {
	            cursor = null;
	        }
	        return elemento;
	}
}
