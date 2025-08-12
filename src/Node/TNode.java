package Node;

import Position.Position;
import PositionList.ListaDoblementeEnlazada;
import PositionList.PositionList;

public class TNode<E> implements Position<E> {
	
	private E elem;
	private TNode<E> padre;
	private PositionList<TNode<E>> hijos;
	
	public TNode(TNode<E> f, E e) {
		padre = f;
		elem = e;
		hijos = new ListaDoblementeEnlazada<TNode<E>>();
	}

	public void setElem(E e) {
		elem = e;
	}
	
	public void setPadre(TNode<E> f) {
		padre = f;
	}
	
	@Override
	public E element() {
		return elem;
	}
	
	public TNode<E> getPadre() {
		return padre;
	}
	
	public PositionList<TNode<E>> getHijos() {
		return hijos;
	}

}