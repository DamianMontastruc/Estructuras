package Graph;

import Position.Position;
import PositionList.ListaDoblementeEnlazada;
import PositionList.PositionList;

public class VerticeD<V, E> implements Vertex<V> {

	protected V rotulo; 
	protected Position<Vertex<V>> posicion; 
	protected ListaDoblementeEnlazada<Edge<E>> listaDeIncidentes; 
	protected ListaDoblementeEnlazada<Edge<E>> listaDeEmergentes; 
	
	public VerticeD (V r) {
		rotulo = r;
		listaDeIncidentes = new ListaDoblementeEnlazada<>(); 
		listaDeEmergentes = new ListaDoblementeEnlazada<>(); 
	}
	
	public void setIncidente (Edge<E> i) {
		listaDeIncidentes.addLast(i);
	}
	
	public void setEmergente (Edge<E> e) {
		listaDeEmergentes.addLast(e);
	}
	
	public void setPosicion (Position<Vertex<V>> p) {
		posicion = p; 
	}
	
	public void setRotulo (V r) {
		rotulo = r; 
	}
	
	public PositionList<Edge<E>> getListaIncidentes () {
		return listaDeIncidentes; 
	}
	
	public PositionList<Edge<E>> getListaEmergentes () {
		return listaDeEmergentes; 
	}
	
	public Position<Vertex<V>> getPosicion () {
		return posicion; 
	}
	
	@Override
	public V element() {
		return rotulo;
	}

	
}