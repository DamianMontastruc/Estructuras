package Graph;

import Position.Position;


public class ArcoD<V, E> implements Edge<E> {
	
	protected E rotulo; 
	protected Position<Edge<E>> posicion, PosV1Emergente, PosV2Incidente; 
	protected Vertex<V> v1, v2; 

	
	public ArcoD (Vertex<V> v1, Vertex<V> v2, E e) {
		this.v1 = v1; 
		this.v2 = v2; 
		rotulo = e; 
	}
	
	public void setV1 (Vertex<V> v) {
		v1 = v; 
	}
	
	public void setRotulo (E e) {
		rotulo = e; 
	}
	
	public void setPosicion (Position<Edge<E>> e) {
		posicion = e;
	}
	
	public void setPosV1Emergente (Position<Edge<E>> e) {
		PosV1Emergente = e;
	}
	
	public void setPosV2Incidente (Position<Edge<E>> e) {
		PosV2Incidente = e;
	}
	
	public Vertex<V> getV1 () {
		return v1; 
	}
	
	public Vertex<V> getV2 () {
		return v2; 
	}
	
	public Position<Edge<E>> getPosicion () {
		return posicion; 
	}
	
	public Position<Edge<E>> getPosicionEmergente () {
		return PosV1Emergente; 
	}
	
	public Position<Edge<E>> getPosicionIncidente () {
		return PosV2Incidente; 
	}
	
	@Override
	public E element() {
		// TODO Auto-generated method stub
		return rotulo;
	}

}