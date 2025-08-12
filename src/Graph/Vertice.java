package Graph;

import Position.Position;
import PositionList.ListaDoblementeEnlazada;
import PositionList.PositionList;

public class Vertice<V, E> implements Vertex<V> {
	
	private Position<Vertice<V,E>> posVertice;
	private V rotulo;
	private ListaDoblementeEnlazada<Arco<V,E>> listaAdyacentes;
	
	public Vertice(V r) {
		rotulo = r;
		listaAdyacentes = new ListaDoblementeEnlazada<>();
	}
	
	@Override
	public V element() {
		return rotulo;
	}
	
	public Position<Vertice<V,E>> getPosVertice() {
		return posVertice;
	}
	
	public PositionList<Arco<V,E>> getLdeAdyacencia() {
		return listaAdyacentes;
	}
	
	public void setElem(V r) {
		rotulo = r;
	}
	
	public void setPosVertice(Position<Vertice<V,E>> p) {
		posVertice = p;
	}
	
	public void setAdyacente(Arco<V,E> a) {
		listaAdyacentes.addLast(a);
	}

}