package Tree;

import java.util.Iterator;

import Node.NodeD;
import Node.TNode;
import Position.Position;
import PositionList.BoundaryViolationException;
import PositionList.InvalidPositionException;
import PositionList.ListaDoblementeEnlazada;
import PositionList.PositionList;

public class Arbol<E> implements Tree<E> {
	
	protected int cant;
	protected TNode<E> raiz;
	
	public Arbol() {
		cant=0;
		raiz=null;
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
	public Iterator<E> iterator() {
		ListaDoblementeEnlazada<E> iterador = new ListaDoblementeEnlazada<E>();
		if(!isEmpty()) {
			preOrden(iterador,raiz);
		}
		return iterador.iterator();
	}
	
	private  void preOrden(PositionList<E> lista, TNode<E> nodo) {
		lista.addLast(nodo.element());
		for(TNode<E> aux : nodo.getHijos() ) {
			preOrden(lista, aux);
		}
	}

	@Override
	public Iterable<Position<E>> positions() {
		 PositionList<Position<E>> lista = new ListaDoblementeEnlazada<>();
		    if (!isEmpty()) {
		        preOrdenPositions(lista, raiz);
		    }
		    return lista;
	}
	
	private void preOrdenPositions(PositionList<Position<E>> lista, TNode<E> nodo) {
	    lista.addLast(nodo);
	    for (TNode<E> hijo : nodo.getHijos()) {
	        preOrdenPositions(lista, hijo);
	    }
	}
	
	private TNode<E> checkPosition(Position<E> p) throws InvalidPositionException {
		if(isEmpty() || p == null) {
			throw new InvalidPositionException("La posición no es válida");
		}
		return (TNode<E>) p;
	} 

	@Override
	public E replace(Position<E> v, E e) throws InvalidPositionException {
		TNode<E> nodo = checkPosition(v);
		E retorno = nodo.element();
		nodo.setElem(e);
		return retorno;
	}

	@Override
	public Position<E> root() throws EmptyTreeException {
		if(raiz==null) {
			throw new EmptyTreeException("El arbol no tiene raíz");
		}
		return raiz;
	}

	@Override
	public Position<E> parent(Position<E> v) throws InvalidPositionException, BoundaryViolationException {
		TNode<E> nodo = checkPosition(v);
		if(nodo==raiz) {
			throw new BoundaryViolationException("El nodo no tiene padre porque es la raíz");
		}
		return nodo.getPadre();
	}

	@Override
	public Iterable<Position<E>> children(Position<E> v) throws InvalidPositionException {
		TNode<E> nodo = checkPosition(v);
		ListaDoblementeEnlazada<Position<E>> ite = new ListaDoblementeEnlazada<Position<E>>();
		for(Position<E> actual : nodo.getHijos()) {
			ite.addLast(actual);
		}
		return ite;
	}

	@Override
	public boolean isInternal(Position<E> v) throws InvalidPositionException {
		TNode<E> nodo = checkPosition(v);
		return nodo.getHijos().size()!=0;
	}

	@Override
	public boolean isExternal(Position<E> v) throws InvalidPositionException {
		TNode<E> nodo = checkPosition(v);
		return nodo.getHijos().size()==0;
	}

	@Override
	public boolean isRoot(Position<E> v) throws InvalidPositionException {
		TNode<E> nodo = checkPosition(v);
		return nodo==raiz;
	}

	@Override
	public void createRoot(E e) throws InvalidOperationException {
		if(raiz!=null) {
			throw new InvalidOperationException("El arbol ya tiene raiz");
		}
		raiz = new TNode<E>(null, e);
	}

	@Override
	public Position<E> addFirstChild(Position<E> p, E e) throws InvalidPositionException {
		TNode<E> nodo = checkPosition(p);
		TNode<E> nuevo = new TNode<E>(nodo, e);
		nodo.getHijos().addFirst(nuevo);
		return nuevo;
	}

	@Override
	public Position<E> addLastChild(Position<E> p, E e) throws InvalidPositionException {
		TNode<E> nodo = checkPosition(p);
		TNode<E> nuevo = new TNode<E>(nodo, e);
		nodo.getHijos().addLast(nuevo);
		return nuevo;
	}

	@Override
	public Position<E> addBefore(Position<E> p, Position<E> rb, E e) throws InvalidPositionException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Position<E> addAfter(Position<E> p, Position<E> lb, E e) throws InvalidPositionException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void removeExternalNode(Position<E> p) throws InvalidPositionException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void removeInternalNode(Position<E> p) throws InvalidPositionException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void removeNode(Position<E> p) throws InvalidPositionException {
		// TODO Auto-generated method stub
		
	}

}
